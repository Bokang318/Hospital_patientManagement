/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.hospital_patientmanagement;


import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Bokang
 */
public class BedManagerTest {
    
    private BedManager bedManager;
    
    @BeforeEach
    public void setUp() 
    {
        bedManager = new BedManager();
    }
    
    private Inpatient createInpatient(String id)
    {
        return new Inpatient(
                id, "Inpatient" 
                ,id, 40,
                Gender.OTHER,
                "Ward 1","Not Allocated");
    }
    
    @Test
    void allocateABed()
    {
        Inpatient patient = createInpatient("P001");
        
        assertTrue(bedManager.allocateBed(patient));
        assertNull(bedManager.allocateBed(patient));
        assertNotNull(bedManager.findPatientBed("P001"));
        assertEquals("B01",patient.getBedNumber());
    }
    
    @Test
    void releaseBed()
    {
        Inpatient patient = createInpatient("P002");
        
        assertTrue(bedManager.allocateBed(patient));
        assertTrue(bedManager.releaseBed("P002"));
        
        assertEquals(0,bedManager.getOccupiedCount());
        assertNull(bedManager.findPatientBed("P002"));
        assertEquals("Not Allocated",patient.getBedNumber());
        
    }
    
    @Test
    void preventAllocatingAnOccupiedBed()
    {
        Inpatient first = createInpatient("P003");
        Inpatient second = createInpatient("P004");
        
        assertTrue(bedManager.allocateBed(first,"B01"));
        assertFalse(bedManager.allocateBed(second,"B01"));
        
        assertEquals(1,bedManager.getOccupiedCount());
        assertEquals("P003",bedManager.findBed("B01").getInpatient().getPatientID());
    }
    
    
    @Test
    void preventBedAllocationWhenAllBedsAreOccupied()
    {
        for(int i=1; i <=20;i++)
        {
            Inpatient patient =  createInpatient(String.format("P%03d", i));
            assertTrue(bedManager.allocateBed(patient));
            
            assertEquals(20,bedManager.getOccupiedCount());
            assertEquals(20,bedManager.getAvailableCount());
        }
        Inpatient extraPatient = createInpatient("P021");
        
        assertFalse(bedManager.allocateBed(extraPatient));
        assertEquals(20,bedManager.getOccupiedCount());
    }
    
    @Test
    void wardHasTwentyBedsInFourByFiveLayout()
    {
        Bed[][] beds = bedManager.getBeds();
        
        assertEquals(4,beds.length);
        assertEquals(5,beds[0].length);
        assertEquals(20,bedManager.getTotalBedCount());
    }
    
    @Test
    void onlyInpatientsCanBeAllocatedThroughBedManager()
    {
        Patient outpatient = new Patient(
                "P100","Out",
                "Patient",30,
                Gender.FEMALE,
                "flu",
                PatientCategory.OUTPATIENT);
        
        assertThrows(ClassCastException.class, ()->
        {
           bedManager.allocateBed((Inpatient) outpatient); 
        });
        
        assertEquals(0,bedManager.getOccupiedCount());
    }
}
