/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospital_patientmanagement;



/**
 *
 * @author Bokang
 */
class Patient extends Person {
        private String patientID;
        private int age;
        Gender gender;
        private String medicalCondition;
        private PatientCategory patientCategory;
    
    
    public Patient(String patientID,String firstName,String lastName, int age,
            Gender gender,String medicalCondition,PatientCategory patientCategory)
    {
        super(firstName, lastName);
        
        this.patientID = patientID;
        this.age = age;
        this.gender = gender;
        this.medicalCondition = medicalCondition;
        this.patientCategory = patientCategory;
        
    }
    
    
    public String getPatientID()
    {
        return patientID;
    }
    public void setPatientID(String patientID)
    {
        this.patientID = patientID;
    }
    
     public int getAge()
    {
        return age;
    }
    public void setAge(int age)
    {
        this.age = age;
    }
    
     public Gender getGender()
    {
        return gender;
    }
    public void setGender(Gender gender)
    {
        this.gender = gender;
    }
    
    public String getMedicalCondition()
    {
        return medicalCondition;
    }
    public void setMedicalCondition(String medicalCondition)
    {
        this.medicalCondition = medicalCondition;
    }
    
     public PatientCategory getPatientCategory()
    {
        return patientCategory;
    }
    public void setPatientCategory(PatientCategory patientCategory)
    {
        this.patientCategory = patientCategory;
    }
    
    public void displayDetails()
    {
        System.out.println("Patient ID: "+patientID);
        System.out.println("Name: "+getFullName());
        System.out.println("Age: "+age);
        System.out.println("Gender : "+gender);
        System.out.println("Medical condition: "+medicalCondition);
        System.out.println("Category: "+patientCategory);
    }
    @Override
     public String toString()
    {
        return "Patient ID: "+ patientID
                +"\nName: "+ getFullName()
                +"\nAge"+ age
                +"\nGender: "+ gender
                +"\nMedical Condition: "+medicalCondition 
                +"\nCategory: "+ patientCategory;
    }
   
    
 
      

      
    }

