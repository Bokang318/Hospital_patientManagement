/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospital_patientmanagement;

/**
 *
 * @author Bokang
 */
public class ReportManager {
    
    private final PatientManager patientManager;
    private final BedManager bedManager;
    
    public ReportManager(PatientManager patientManager,BedManager bedManager)
    {
      this.patientManager =patientManager;
      this.bedManager = bedManager;
    }
    
    public void displayAllPatients()
    {
        System.out.println("========= ALL REGISTERED PATIENTS =======");
        patientManager.displayAllPatients();
    }
    
    public void displayAvailableBeds()
    {
        System.out.println("========= AVAILABLE BEDS =======");
        bedManager.displayAvailableBeds();
    }
    
    public void displayOccupiedBeds()
    {
        System.out.println("========= OCCUPIED BEDS =======");
        bedManager.displayOccupiedBeds();
    }
    
    public void displayTotalPatients()
    {
        System.out.println(
                "Total registered patients: "
                 + patientManager.getPatientCount());
    }
    
    public void displayTotalOccupiedBeds()
    {
        System.out.println(
                "Total occupied beds: "
                 + bedManager.getOccupiedCount());
    }
    
 
    
    public int getTotalRegisteredPatients()
    {
        return patientManager.getPatientCount();
    }
    
    public int getTotalOccupiedBeds()
    {
        return bedManager.getOccupiedCount();
    }
    
    public double getWardOccupancyPercentage()
    {
        int totalBeds = bedManager.getTotalBedCount();
        
        if(totalBeds == 0)
        {
            return 0.0;
        }
        return((double)bedManager.getOccupiedCount()/totalBeds) * 100.0;
    }
    
    public void displaySummary()
    {
        System.out.println("\n========== HOSPITAL REPORT ==========");
        System.out.println("Total registered patients: "
                + getTotalRegisteredPatients());
        System.out.println("Total occupied beds: "
                + getTotalOccupiedBeds());
        System.out.println("Ward occupancy percentage: %.2f%%%n"
                + getWardOccupancyPercentage());
    }
}
