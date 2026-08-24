/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospital_patientmanagement;

/**
 *
 * @author Bokang
 */
public class Bed {
    
    private String bedID;
    private Inpatient inpatient;
    
    
    public Bed(String bedID)
    {
        this.bedID = bedID;
        this.inpatient = null;
        
    }
    
    public String getBedID()
    {
        return bedID;
    }
    
    public Inpatient getInpatient()
    {
        return inpatient;
    }
    
    public boolean isOccupied()
    {
        return inpatient != null;
    }
    
    public boolean allocatePatient(Inpatient inpatient)
    {
        if(inpatient == null || isOccupied())
        {
            return false;
        }
        this.inpatient = inpatient;
        inpatient.setBedNumber(bedID);
        return true;
    }
    
    public boolean releaseBed()
    {
        if(!isOccupied())
        {
            return false;
        }
        inpatient.setBedNumber("Not Allocated");
        inpatient = null;
        return true;
    }
    
    @Override
    public String toString()
    {
        if(isOccupied())
        {
            return bedID + "- OCCUPIED -"
                    +inpatient.getFullName()
                    +" ("+ inpatient.getPatientID()+ ")";
        }
        return bedID + " - AVAILABLE -";
    }
}
