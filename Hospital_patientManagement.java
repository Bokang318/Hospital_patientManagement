/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.hospital_patientmanagement;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Bokang
 */
public class Hospital_patientManagement {
    private static final Scanner scan = new Scanner(System.in);
    private static final PatientManager patientManager = new PatientManager();
    private static final BedManager bedManager = new BedManager();
    private static final ReportManager reportManager = new ReportManager(patientManager, bedManager);

    public static void main(String[] args) {
        boolean running = true;
        
        while(running)
        {
            displayMainMenu();
            
            int choice = getIntInput("Enter your choice: ");
            
            switch(choice)
            {
                case 1 -> patientMenu();
                case 2 -> bedMenu();
                case 3 -> reportMenu();
                case 4 -> {
                    running = false;
                    System.out.println("Thank you for using Hospital Management System.");
                }
                default -> System.out.println("Invalid option entered. Please choose1,2 or 3.");
            }
        }
            
        
    }
    
    public static void displayMainMenu()
    {
        System.out.println();
        System.out.println("=====================================");
        System.out.println("    HOSPITAL MANAGEMENT SYSTEM");
        System.out.println("=====================================");
        System.out.println("1.Patient Management");
        System.out.println("2.Bed Management");
        System.out.println("3.Reports");
        System.out.println("4.Exit");
        System.out.println("=====================================");
    }
    
    public static void patientMenu()
    {
        boolean back = false;
        
        while(!back)
        {
            System.out.println("=====================================");
            System.out.println("    PATIENT MANAGEMENT");
            System.out.println("=====================================");
            System.out.println("1.Register Patient");
            System.out.println("2.Search Patient");
            System.out.println("3.Update Patient");
            System.out.println("4. Delete Patient");
            System.out.println("5.Display All Patients");
            System.out.println("6. Sort by Surname");
            System.out.println("7. Sort by Patient ID");
            System.out.println("8.Return to Main Menu");
            System.out.println("=====================================");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch(choice)
            {
                case 1 -> registerPatient();
                case 2 -> searchPatient();
                case 3 -> updatePatient();
                case 4 -> deletePatient();
                case 5 -> patientManager.displayAllPatients();
                case 6 -> displaySorted(patientManager.sortBySurname(
                            patientManager.getPatientArray()));
                case 7 -> displaySorted(patientManager.sortByPatientID(
                    patientManager.getPatientArray()));
                case 8 -> back = true;
                default -> System.out.println("Invalid option.");
            }
        }
    }
    
    
    private static void registerPatient()
    {
        System.out.println("======== REGISTER PATIENT ========");
        
        String id = getStringInput("Patient ID: ");
        
        if(patientManager.searchPatient(id) != null)
        {
            System.out.println("A patient with this ID already exists.");
        }
        
        String firstName = getStringInput("Enter First Name: ");
        String lastName = getStringInput("Enter Last Name: ");
        int age = getPositiveInt("Enter Age: ");
        Gender gender = getGender();
        String condition = getStringInput("Enter Medical Condition");
        PatientCategory category = getPatientCategoryInput();
        
        Patient patient;
        
        if(category == PatientCategory.INPATIENT)
        {
            patient = new Inpatient(
                    id, firstName, lastName, age, gender, 
                    condition, "Ward 1");
        }
        else
        {
            patient = new Patient(
                    id, firstName, lastName, age, gender, 
                    condition,category);
        }
        
        if (patientManager.registerPatient(patient))
        {
            System.out.println("Patient registered successfully.");
        }
    }
    
    private static void searchPatient()
    {
        System.out.println("======= SEARCH PATIENT ========");
        
        
        String id = getStringInput("Enter Patient ID: ");
        Patient patient = patientManager.searchPatient(id);
        
        if(patient == null)
        {
            System.out.println("Patient not found: ");
            System.out.println("------------------------------");
        }
        else
        {
            patient.displayDetails();
        }
    }
    
    
    public static void updatePatient()
    {
        System.out.println("======= UPDATE PATIENT ========");
        
        String id = getStringInput("Enter Patient ID");
        
        Patient patient = patientManager.searchPatient(id);
        
        if(patient == null)
        {
            System.out.println("Patient was not found.");
        }
        System.out.println();
        System.out.println("Current patient details: ");
        System.out.println(patient);
        
        System.out.println();
        System.out.println("Enter new details.");
        
        String firstName = getStringInput("Enter First Name: ");
        String lastName = getStringInput("Enter Last Name: ");
        int age = getPositiveInt("Enter Age: ");
        Gender gender = getGender();
        String condition = getStringInput("Enter Medical Condition: ");
        PatientCategory category = getPatientCategoryInput();
        
        if(patientManager.updatePatient(id, firstName, lastName, age, gender, condition, category))
        {
            System.out.println("Patient updated successfully.");
        }
        else
        {
            System.out.println("Patient could not be updated.");
        }
    }
    
    
    private static void deletePatient()
    {
        System.out.println("======= DELETE PATIENT ========");
        
        String id = getStringInput("Enter Patient ID");
        
        if(patientManager.deletePatient(id))
        {
            System.out.println("Patient deleted successfully.");
        }
        else
        {
            System.out.println("Patient was not found.");
        }
    }
    
    
    private static void bedMenu()
    {
        boolean back = false;
        
        while(!back)
        {
            System.out.println("=====================================");
            System.out.println("    BED MANAGEMENT");
            System.out.println("=====================================");
            System.out.println("1.Allocate First Available Bed");
            System.out.println("2.Allocate Specific Bed");
            System.out.println("3.Release Bed");
            System.out.println("4.Display Ward Layout");
            System.out.println("5.Display Available Beds");
            System.out.println("6.Display Occupied Beds");
            System.out.println("7.Return to Main Menu");
            System.out.println("=====================================");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch(choice)
            {
                case 1:
                    allocateFirstAvailableBed();
                    break;
                case 2:
                    allocateSpecificBed();
                case 3:
                    releaseBed();
                    break;
                case 4:
                    bedManager.displayWardLayout();
                    break;
                case 5:
                    bedManager.displayAvailableBeds();
                    break;
                case 6:
                    bedManager.displayOccupiedBeds();
                case 7:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
    
    
    private static Inpatient findInpatient()
    {
        String id = getStringInput("Enter Inpatient ID");
        Patient patient = patientManager.searchPatient(id);
        
        if(patient instanceof Inpatient inpatient)
        {
            return inpatient;
        }
        if(patient == null)
        {
            System.out.println("Patient not found.");
        }
        else
        {
            System.out.println("Only Inpatients can be allocated a hospital bed.");
        }
        return null;
    }
    
    public static void allocateFirstAvailableBed()
    {
        Inpatient inpatient = findInpatient();
        
        if(inpatient != null)
        {
            if(bedManager.allocateBed(inpatient))
            {
                System.out.println("Bed allocated successfully.");
            }
            else
            {
                System.out.println(
                        "Bed allocation failed. The patient may already have a bed"
                    + " or all beds are occupied.");
            }
        }
    }
    
    public static void allocateSpecificBed()
    {
        Inpatient inpatient = findInpatient();
        
        if(inpatient == null)
        {
            return;
        }
        
        String bedID = getStringInput("Enter bed ID (for example B05)");
        
        if(bedManager.allocateBed(inpatient, bedID))
        {
            System.out.println("Bed allocated successfully.");
        }
        else
        {
            System.out.println(
                    "Bed allocation failed. Check that the bed exists, "
                    +"is available, and the patient has no other bed");
        }
    }
    
    public static void releaseBed()
    {
        System.out.println();
        System.out.println("======= RELEASE BED ========");
        String id = getStringInput("Enter Inpatient ID: ");
        if(bedManager.releaseBed(id))
        {
            System.out.println(
                    "Bed released successfully.");
        }
        else
        {
            System.out.println(
            "The patient is not currently occupying a bed.");
        }
    }
    
    
    private static void reportMenu()
    {
        boolean back = false;
        
        while(!back)
        {
            System.out.println("=====================================");
            System.out.println("             REPORTS ");
            System.out.println("=====================================");
            System.out.println("1.Display All Registered Patients");
            System.out.println("2.Display Available Beds");
            System.out.println("3.Display Occupied Beds");
            System.out.println("4.Display Total  Registered Patients");
            System.out.println("5. Display Total Occupied Beds");
            System.out.println("6.Display Ward Occupancy Percentage");
            System.out.println("7.Return to Main Menu");
            System.out.println("=====================================");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch(choice)
            {
                case 1:
                    reportManager.displayAllPatients();
                    break;
                case 2:
                    reportManager.displayAvailableBeds();
                case 3:
                    reportManager.displayOccupiedBeds();
                    break;
                case 4:
                    reportManager.getTotalRegisteredPatients();
                    break;
                case 5:
                    reportManager.getTotalOccupiedBeds();
                    break;
                case 6:
                    reportManager.getWardOccupancyPercentage();
                case 7:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
    
   private static int getPositiveInt(String message) {
        while (true) {
            int value = getIntInput(message);

            if (value > 0) {
                return value;
            }

            System.out.println("Please enter a positive number.");
        }
    }
   
   public static int getIntInput(String message)
    {
        while(true)
        {
            try
            {
                System.out.println(message);
                int value = scan.nextInt();
                scan.nextLine();
                return value;
            }
            catch(InputMismatchException e)
            {
                System.out.println(
                        "Invalid input. Please enter a number.");
                scan.nextLine();
            }  
        }
    }
    
    public static String getStringInput(String message)
    {
        System.out.println(message);
        return scan.nextLine().trim();
    }
    public static Gender getGender()
    {
        Gender[] genders = Gender.values();
        while(true)
        {
            System.out.println();
            System.out.println("Select Gender: ");
            
            for(int i = 0;i < genders.length;i++)
            {
                System.out.println((i+1)+". "+genders[i]);
            }
            
            int choice = getIntInput("Enter your choice: ");
            
            if(choice >= 1 && choice <= genders.length)
            {
                return genders[choice - 1];
            }
            System.out.println(
                    "Invalid gender.");
        }
    }
    
    
    public static PatientCategory getPatientCategoryInput()
    {
        PatientCategory[] categories = PatientCategory.values();
        while(true)
        {
            System.out.println();
            System.out.println("Select Patient Category: ");
            for(int i = 0;i < categories.length;i++)
            {
                System.out.println((i+1)+". "+categories[i]);
            }
            
            int choice = getIntInput("Enter your choice: ");
            
            if(choice >= 1 && choice <= categories.length)
            {
                return categories[choice - 1];
            }
            System.out.println(
                    "Invalid category.");
        }
        }
    
    public static void displaySorted(Patient[] patients)
    {
        System.out.println("\n========== SORTED PATIENTS =========");
        
        for(Patient patient : patients)
        {
            System.out.println("-----------------------------------------");
            patient.displayDetails();
        }
    }
}
   

    

    

