/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospital_patientmanagement;

/**
 *
 * @author Bokang
 */
public class Inpatient extends Patient {
    private String wardNumber;
    private String bedNumber;
    
    public Inpatient(String id, String firstName, String lastName, int age, Gender gender, String condition, String wardNumber)
    {
        super(
                id,
                firstName,
                lastName,
                age,
                gender,
                condition,
                PatientCategory.INPATIENT);
        
        this.wardNumber = wardNumber;
        this.bedNumber = bedNumber;
    }
    
    public String getWardNumber()
    {
        return wardNumber;
    }
    public void setWardNumber(String WARD_NUMBER)
    {
        this.wardNumber = wardNumber;
    }
    
    public String getBedNumber()
    {
        return bedNumber;
    }
    public void setBedNumber(String bedID)
    {
        this.bedNumber = bedNumber;
    }
    
    @Override
    public void displayDetails()
    {
         super.displayDetails();
         System.out.println("Ward Number: "+wardNumber);
         System.out.println("Bed Number: "+bedNumber);
    }
    
    @Override
    public String toString()
    {
        return super.toString()
                +"\nWard Number: "+wardNumber
                +"\nBed Number: "+bedNumber;
    }
}
