/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospital_patientmanagement;

/**
 *
 * @author Bokang
 */
public class BedManager {
    
    private final Bed [][] beds;
    
    private static final int ROWS = 4;
    private static final int COLUMNS = 5;
    private static final String WARD_NUMBER = "Ward 1";
    
    
    
    public BedManager()
    {
        beds = new Bed[ROWS][COLUMNS];
        
        int bedNumber = 1;
        
        for (int row = 0; row < ROWS;row++)
        {
            for(int column = 0; column < COLUMNS;column++)
            {
             String bedID = String.format("B%02d", bedNumber);
             beds[row][column] = new Bed(bedID);
             bedNumber++;
        }
    } 
}
    
    public Bed[][] getBeds()
    {
        return beds;
    }
    
    public int getTotalBedCount()
    {
        return beds.length * beds [0].length;
    }
    
    public int getOccupiedCount()
   {
       int count = 0;
       
       for(int row = 0; row <beds.length;row++)
       {
           for(int column = 0; column <beds[row].length; column++)
           {
               if(beds[row][column].isOccupied())
               {
                   count++;
               }
           }
       }
       return count;
   }
    
    public int getAvailableCount()
    {
        return getTotalBedCount() - getOccupiedCount();
    }
    
    
    public boolean allocateBed(Inpatient inpatient)
            {
                if(inpatient == null)
                {
                    System.out.println("Patient does not exist.");
                    return false;
                    
                }
                if(findPatientBed(inpatient.getPatientID()) != null)
                {
                    System.out.println("Only Inpatients may be allocated a bed");
                    return false;
                }
                for(int row = 0; row < beds.length;row++)
                {
                    for(int column = 0; column <beds.length;column++)
                    {
                        if(!beds[row][column].isOccupied())
                        {
                            beds[row][column].allocatePatient(inpatient);
                            inpatient.setWardNumber(WARD_NUMBER);
                            return true;
                        }
                    }
                }
                System.out.println("No beds are available.");
                return false;
            }
    
    public boolean allocateBed(Inpatient inpatient, String bedID)
    {
        if ( inpatient == null || bedID == null)
        {
            return false;
        }
        if (findPatientBed(inpatient.getPatientID()) != null)
        {
            return false;
        }
        Bed bed = findBed(bedID);
        boolean allocated = bed.allocatePatient(inpatient);
        if(allocated)
        {
            inpatient.setWardNumber(WARD_NUMBER);
        }
        return allocated;
    }
    
    
   public boolean releaseBed(String patientID)
   {
       Bed bed = findPatientBed(patientID);
       if(bed == null)
       {
           return false;
       }
       
       return bed.releaseBed();
   }
   
   
   public Bed findBed(String bedID)
   {
       if(bedID == null)
       {
           return null;
       }
       for(int row = 0; row < beds.length;row++)
       {
           for(int column = 0; column < beds[row].length;column++)
           {
               if(beds[row][column].getBedID().equalsIgnoreCase(bedID.trim()))
                   {
                      return beds[row][column]; 
                   }
           }
       }
       System.out.println("Patient is not currently occupying a hospital bed.");
       return null;
   }
   
   public Bed findPatientBed(String patientID)
   {
       if(patientID == null)
       {
           return null;
       }
   
       for(int row = 0; row < beds.length;row++)
       {
           for(int column = 0; column < beds[row].length;column++)
           {

                   if (beds[row][column].isOccupied() &&beds[row][column].getInpatient().getPatientID().equalsIgnoreCase(patientID.trim()))
                   {
                      return beds[row][column]; 
                   }
           }
       }
       return null;
   }
   
   public void displayBeds(Bed[][] ward)
   {
       if(ward == null || ward.length == 0)
       {
           
       }
       
       for(int row = 0; row < ward.length; row++)
       {
           for(int column = 0; column < ward.length; column++)
           {
               System.out.println("["+ward[row][column].getBedID()
               +" "+ (ward[row][column].isOccupied()
               ? "OCCUPIED"
               : "AVAILABLE")+ "]");
           }
       }
   }
   
   public void displayWardLayout()
           {
             System.out.println("\n========= "+ WARD_NUMBER+ " ==========");
             displayBeds(beds);
             System.out.println("========================================");
           }
   
   public void displayAvailableBeds()
   {
       System.out.println("======= AVAILABLE BEDS ========");
       
       boolean availableFound = false;
       
       for(int row = 0; row < beds.length;row++)
       {
           for (int column = 0; column < beds[row].length;column++)
           {
               if(beds[row][column].isOccupied())
               {
                   System.out.println(beds[row][column]);
                   availableFound = true;
               } 
           }
           
       }
       if(!availableFound)
       {
           System.out.println("There are no occupied beds.");
       }
   }
   
   public void displayOccupiedBeds()
   {
       System.out.println("======= OCCUPIED BEDS ========");
       
       boolean occupiedFound = false;
       
       for(int row = 0; row < beds.length;row++)
       {
           for (int column = 0; column < beds[row].length;column++)
           {
               if(beds[row][column].isOccupied())
               {
                   System.out.println(beds[row][column]);
                   occupiedFound = true;
               } 
           }
           
       }
       if(!occupiedFound)
       {
           System.out.println("There are no occupied beds.");
       }
      
       
   }
}
   
  
