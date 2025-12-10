package Course_Project;

import javax.swing.*;
import java.util.Scanner;

public class MAIN {
    public static void main(String[] args) {
    	String filePath = System.getProperty("user.home") + "/Desktop/information.ser";

    	    CSR clinic = CSR.loadTablesFromDisc(filePath);
    	    if (clinic == null) {
    	        clinic = new CSR("Health Clinic");
    	        addInformation(clinic); 
    	        clinic.saveTablesToDisc(filePath);
    	    }

          String[] options = {"Console Mode", "GUI Mode"};
          int choice = JOptionPane.showOptionDialog(
              null,
              "Choose the mode to run the program:",
              "Program Mode Selection",
              JOptionPane.DEFAULT_OPTION,
              JOptionPane.INFORMATION_MESSAGE,
              null,
              options,
              options[0]
          );

          if (choice == 0) {
              System.out.println("Running in Console Mode...");
              runConsoleMode(clinic, filePath);
          } else if (choice == 1) {
              System.out.println("Running in GUI Mode...");
              launchGUIMode(clinic);
          } else {
              System.out.println("No mode selected. Exiting program.");
          }
      }
    private static void launchGUIMode(CSR clinic) {
        SwingUtilities.invokeLater(new Runnable() {
           @Override
            public void run() {
                new MainGUI(clinic);
            }
        });
    
    }
    private static void runConsoleMode(CSR clinic, String filePath) {
        Scanner scanner = new Scanner(System.in);
        Runnable save_info = new Runnable() {
            @Override
            public void run() {
                clinic.saveTablesToDisc(filePath);
            }
        };

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Clinic Information");
            System.out.println("2. List of the doctors in each section");
            System.out.println("3. All current rendezvous in the hospital");
            System.out.println("4. Search a doctors schedule to see availability");
            System.out.println("5. Register a new Patient");
            System.out.println("6. Delete a patient by its id");
            System.out.println("7. List of all patients registered");
            System.out.println("8. Create a new rendezvous (Make sure you create the rendezvous within 2 weeks and between 9 pm - 12 pm and 13 pm - 17 pm");
            System.out.println("9. Remove reservation of a certain patient");
            System.out.println("10. Exit");

            int option = Integer.parseInt(scanner.nextLine());

            switch (option) {
                case 1:
                    clinic.listHospitals();
                    break;
                case 2:
                    clinic.listDoctorsInSections();
                    break;
                case 3:
                    clinic.listRendezvous();
                    break;
                case 4:
                    clinic.seeDoctorsAvailibilty();
                    break;
                case 5:
                    clinic.addPatientByUser();
                    new Thread(save_info).start(); 
                    break;
                case 6:
                    clinic.removePatientByUser();
                    new Thread(save_info).start(); 
                    return;
                case 7:
                    clinic.listPatients();
                    break;
                case 8:
                    clinic.createRendezvousFromInput();
                    new Thread(save_info).start(); 
                    break;
                case 9:
                    clinic.removeRendezvousByUser();
                    new Thread(save_info).start(); 
                    break;
                case 10:
                    System.out.println("Close the reservation system.");
                    System.exit(0);
                    break;
                default:
            }
        }
    }


    private static void addInformation(CSR clinic) {
       
        Hospital hos1 = new Hospital("North Hospital", 1);
        Hospital hos2 = new Hospital("West Hospital", 2);
        Hospital hos3 = new Hospital("South Hospital", 3);

        clinic.addHospital(hos1);
        clinic.addHospital(hos2);
        clinic.addHospital(hos3);


        Section sec1Hos1 = new Section("Emergency Care", 1001, hos1);
        Section sec2Hos1 = new Section("Cardiology", 1002, hos1);
        Section sec3Hos1 = new Section("Neurology", 1003, hos1);
        Section sec4Hos1 = new Section("Pediatrics", 1004, hos1);

        Section sec1Hos2 = new Section("Emergency Care", 1001, hos2);
        Section sec2Hos2 = new Section("Cardiology", 1002, hos2);
        Section sec3Hos2 = new Section("Dermatology", 1005, hos2);
        Section sec4Hos2 = new Section("Dentistry", 1006, hos2);

        Section sec1Hos3 = new Section("Emergency Care", 1001, hos3);
        Section sec2Hos3 = new Section("Eye Health", 1007, hos3);
        Section sec3Hos3 = new Section("Neurology", 1003, hos3);
        Section sec4Hos3 = new Section("Dermatology", 1005, hos3);

        hos1.addSection(sec1Hos1);
        hos1.addSection(sec2Hos1);
        hos1.addSection(sec3Hos1);
        hos1.addSection(sec4Hos1);

        hos2.addSection(sec1Hos2);
        hos2.addSection(sec2Hos2);
        hos2.addSection(sec3Hos2);
        hos2.addSection(sec4Hos2);

        hos3.addSection(sec1Hos3);
        hos3.addSection(sec2Hos3);
        hos3.addSection(sec3Hos3);
        hos3.addSection(sec4Hos3);
        
        try {
           
            sec1Hos1.addDoctor(new Doctor("Dr. Ahmet Yılmaz", 123456701L, 2001, 30));
            sec1Hos1.addDoctor(new Doctor("Dr. Mehmet Demir", 123456702L, 2002, 30));
            sec2Hos1.addDoctor(new Doctor("Dr. Ali Şahin", 123456703L, 2003, 30));
            sec3Hos1.addDoctor(new Doctor("Dr. Hasan Yıldırım", 123456704L, 2004, 40));

            sec1Hos2.addDoctor(new Doctor("Dr. Yusuf Arslan", 123456705L, 2001, 30));
            sec2Hos2.addDoctor(new Doctor("Dr. Hüseyin Kaya", 123456706L, 2002, 30));
            sec2Hos2.addDoctor(new Doctor("Dr. Fatih Kurt", 123456707L, 2003, 40));
            sec3Hos2.addDoctor(new Doctor("Dr. Tamer Şimşek", 123456708L, 2005, 20));

            sec1Hos3.addDoctor(new Doctor("Dr. Emre Özdemir", 123456709L, 2001, 30));
            sec2Hos3.addDoctor(new Doctor("Dr. Selim Bulut", 123456710L, 2007, 30));
            sec3Hos3.addDoctor(new Doctor("Dr. Halil Bozkurt", 123456711L, 2003, 40));
            sec4Hos3.addDoctor(new Doctor("Dr. Orhan Güneş", 123456712L, 2005, 20));
            
        } 
        catch (DuplicateInfoExcpetion e) {
            System.out.println(e.getMessage());
        }
    }
}
