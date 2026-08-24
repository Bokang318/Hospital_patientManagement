/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospital_patientmanagement;
import java.util.ArrayList;

import java.util.List;
/**
 *
 * @author Bokang
 */
public class PatientManager {
    private ArrayList<Patient> patients;
    
    public PatientManager()
    {
        patients = new ArrayList<>();
    }
    
    
    public boolean registerPatient(Patient patient)
    {
        if(patient == null || searchPatient(patient.getPatientID()) != null)
        {
            return false;
        }
        patients.add(patient);
        return true;
    }
    
    
    public Patient searchPatient(String patientID)
    {
        
        if(patientID == null)
        {
            return null;
        }
        for(Patient patient : patients)
        {
            if(patient.getPatientID().equalsIgnoreCase(patientID))
            {
                return patient;
            }
        }
        return null;
    }
    
    
    public boolean deletePatient(String patientID)
    {
        Patient patient = searchPatient(patientID);
        
        if(patient == null)
        {
            return false;
        }
        return patients.remove(patient);
    }
    
    public boolean updatePatient(
            String patientID, String firstName,
            String lastName, int age,
            Gender gender, String condition,
            PatientCategory category)
    {
        Patient patient = searchPatient(patientID);
        
        if(patient != null)
        {
            patient.setFirstName(firstName);
            patient.setLastName(lastName);
            patient.setAge(age);
            patient.setGender(gender);
            patient.setMedicalCondition(condition);
            patient.setPatientCategory(category);
            return true;
        }
        return false;
    }
    
     
    
    public int getPatientCount()
    {
        return patients.size();
    }
    
    public ArrayList<Patient> getPatients()
    {
        return new ArrayList<>(patients);
    }
    
    
    public Patient[] getPatientArray()
    {
        Patient[] patientArray = new Patient[patients.size()];
        
        for(int i=0; i < patients.size();i++)
        {
            patientArray[i] = patients.get(i);
        }
        return patientArray;
    }
    
    public Patient[] sortBySurname(Patient[] patientArray)
    {
        if(patientArray == null)
        {
            return new Patient[0];
        }
        
        for(int i = 0; i < patientArray.length - 1; i++)
        {
            for(int j = 0; j < patientArray.length - 1 - i; j++ )
            {
                if(patientArray[j].getLastName()
                        .compareToIgnoreCase(patientArray[j + 1]
                        .getLastName()) > 0)
                {
                    Patient temp = patientArray[j];
                    patientArray[j] = patientArray[j + 1];
                    patientArray[j + 1] = temp;
                }
            }
        }
       return patientArray;     
    }
    
    public Patient[] sortByPatientID(Patient[] patientArray)
    {
        if(patientArray == null)
        {
            return new Patient[0];
        }
        
        for(int i = 0; i < patientArray.length - 1; i++)
        {
            for(int j = 0; j < patientArray.length - 1 - i; j++ )
            {
                if(patientArray[j].getPatientID()
                        .compareToIgnoreCase(patientArray[j + 1]
                        .getPatientID()) > 0)
                {
                    Patient temp = patientArray[j];
                    patientArray[j] = patientArray[j + 1];
                    patientArray[j + 1] = temp;
                }
            }
        }
       return patientArray;     
    }
    
    public void displayAllPatients()
    {
        if(patients.isEmpty())
        {
            System.out.println("No patients registered.");
        }
        
        for(Patient patient : patients)
        {
            System.out.println("--------------------------------------------------");
            patient.displayDetails();
        }
        
    }
    
    public List<Patient> getPatientsView()
    {
        return List.copyOf(patients);
    }

}
