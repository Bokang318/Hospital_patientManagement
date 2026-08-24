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
public class PatientManagerTest {
    
    private PatientManager manager;
    @BeforeEach
    void setUp() 
    {
        manager = new PatientManager();
    }
    
    private Patient createPatient(String id, String surname)
    {
        return new Patient(
        id,
        "Test",surname,25,
        Gender.OTHER,
        "General",
        PatientCategory.OUTPATIENT);
    }
    
    
    @Test
    void registerPatient()
    {
        Patient patient = createPatient("P001","Smith");
        
        assertTrue(manager.registerPatient(patient));
        assertEquals(1, manager.getPatientCount());
        assertEquals(patient, manager.searchPatient("P001"));
    }
    
    @Test
    void searchForPatient()
    {
        Patient patient = createPatient("P002","Jones");
        manager.registerPatient(patient);
        
        Patient result = manager.searchPatient("P002");
        
        assertNotNull(result);
        assertEquals("Jones", result.getLastName());
    }
    
    @Test
    void updatePatientDetails()
    {
        manager.registerPatient(createPatient("P003", "Smith"));
        
        boolean updated = manager.updatePatient(
                "P003","Updated"
                ,"Brown", 40,
                Gender.FEMALE,
                "Diabetes",
                PatientCategory.EMERGENCY);
        
        assertTrue(updated);
        
        Patient patient = manager.searchPatient("P003");
        
        assertEquals("Updated", patient.getFirstName());
        assertEquals("Brown", patient.getLastName());
        assertEquals(40, patient.getAge());
        assertEquals(Gender.FEMALE, patient.getGender());
        assertEquals("Diabetes", patient.getMedicalCondition());
        assertEquals(PatientCategory.EMERGENCY, patient.getPatientCategory());
    }
        
    
    @Test
    void deletePatient()
    {
        manager.registerPatient(createPatient("P004", "Taylor"));
        
        assertTrue(manager.deletePatient("P004"));
        assertNull(manager.searchPatient("P004"));
        assertEquals(0,manager.getPatientCount());                  
    }
    
    @Test
    void preventDuplicatePatientIDs()
    {
        Patient first = createPatient("P005", "Smith");
        Patient duplicate = createPatient("P005", "Jones");
        
        assertTrue(manager.registerPatient(first));
        assertFalse(manager.registerPatient(duplicate));
        assertEquals(1,manager.getPatientCount());                  
    }
    
    @Test
    void sortedPatientsBySurname()
    {
        manager.registerPatient(createPatient("P003", "Zulu"));
        manager.registerPatient(createPatient("P001", "Brown"));
        manager.registerPatient(createPatient("P002", "Adams"));
        
        Patient[] sorted =manager.sortByPatientID(manager.getPatientArray());
        
        assertEquals("Adams", sorted[0].getPatientID());
        assertEquals("Brown", sorted[1].getPatientID());
        assertEquals("Zulu", sorted[2].getPatientID());
    }
    
    @Test
    void sortedPatientsByPatientID()
    {
        manager.registerPatient(createPatient("P003", "Zulu"));
        manager.registerPatient(createPatient("P001", "Brown"));
        manager.registerPatient(createPatient("P002", "Adams"));
        
        Patient[] sorted =manager.sortByPatientID(manager.getPatientArray());
        
        assertEquals("P001", sorted[0].getPatientID());
        assertEquals("P002", sorted[1].getPatientID());
        assertEquals("P003", sorted[2].getPatientID());
    }
}
