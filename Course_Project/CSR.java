package Course_Project;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Scanner;

public class CSR implements Serializable  {
    private static final long serialVersionUID = 1L;

    private String clinicName;
    private HashMap<Long, Patient> patients;
    private HashMap<Integer, Hospital> hospitals;
    private LinkedList<Rendezvous> rendezvous;
    String filePath = System.getProperty("user.home") + "/Desktop/information.ser";

    public CSR(String name) {
        this.clinicName = name;
        patients = new HashMap<>();
        hospitals = new HashMap<>();
        rendezvous = new LinkedList<>();
    }

    public String getClinicName() {
        return clinicName;
    }
    public HashMap<Long, Patient> getPatients() {
		return patients;
	}

	public HashMap<Integer, Hospital> getHospitals() {
		return hospitals;
	}
	public LinkedList<Rendezvous> getRendezvous() {
		return rendezvous;
	}
    public boolean addPatient(Patient patient) {
        if (patients.containsKey(patient.getNational_id())) {
            System.out.println("Patient with ID " + patient.getNational_id() + " already exists.");
            return false;
        }
        patients.put(patient.getNational_id(), patient);
        System.out.println("Patient added successfully: " + patient.getName());
        saveTablesToDisc(filePath); 
        
        return true;
    }
    public void addPatientByUser() {
        Scanner scanner = new Scanner(System.in);

        try {
          
            System.out.println("Enter patient name: ");
            String name = scanner.nextLine();

            System.out.println("Enter patient national ID: ");
            long nationalId = Long.parseLong(scanner.nextLine());
            Patient patient = new Patient(name, nationalId);
            if (addPatient(patient)) {
                System.out.println("The patient was added successfully.");
            } else {
                System.out.println("Failed to add the patient. A patient with this ID already exists.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid national ID.");
        } catch (Exception e) {
            System.out.println("Error while adding patient: " + e.getMessage());
       
        }
    }
    


    public boolean removePatient(long nationalId) {
        if (!patients.containsKey(nationalId)) {
            System.out.println("Patient with ID " + nationalId + " does not exist.");
            return false;
        }
        Patient removedPatient = patients.remove(nationalId);
        System.out.println("Patient removed successfully: " + removedPatient.getName());
        saveTablesToDisc(filePath); 
        return true;
    }

     public void removePatientByUser() {
        try (Scanner scanner = new Scanner(System.in)) {
			System.out.println("Enter the national ID of the patient to remove: ");
			long nationalId = Long.parseLong(scanner.nextLine());

			boolean success = this.removePatient(nationalId);
			if (success) {
			    System.out.println("The patient was removed successfully.");
			} else {
			    System.out.println("Failed to remove the patient. The patient may not exist.");
			}
		} catch (NumberFormatException e) {
			e.printStackTrace();
		}
    }
    
    
    public boolean addHospital(Hospital hospital) throws IDException {
        if (hospitals.containsKey(hospital.getId())) {
            System.out.println("Hospital with ID " + hospital.getId() + " already exists.");
            return false;
        }
        hospitals.put(hospital.getId(), hospital);
        return true;
    }

    public void listPatients() {
        if (patients.isEmpty()) {
            System.out.println("No patients found.");
        } else {
            System.out.println("List of Patients:");
            for (Patient patient : patients.values()) {
                System.out.println(patient);
            }
        }
    }

    public void listHospitals() {
        if (hospitals.isEmpty()) {
            System.out.println("No hospitals found.");
        } else {
            System.out.println("List of Hospitals:");
            for (Hospital hospital : hospitals.values()) {
                System.out.println(hospital.toString());
            }
        }
    }

    public void createRendezvousFromInput() {
        Scanner scanner = new Scanner(System.in);

        try {
          
            System.out.println("Enter patient national ID: ");
            long nationalId = Long.parseLong(scanner.nextLine());
            Patient patient = patients.get(nationalId);
            if (patient == null) {
                System.out.println("Patient not found. Register the patient to the clinic.");
                System.out.println("Enter patient name: ");
                String name = scanner.nextLine();
                patient = new Patient(name, nationalId);
                addPatient(patient);
            }

            System.out.println("Enter the ID of the desired hospital: ");
            listHospitals();
            int hospitalId = Integer.parseInt(scanner.nextLine());
            System.out.println("Enter section ID to choose the desired section: ");
            Hospital hospital = hospitals.get(hospitalId);
            hospital.showSections();
            int sectionId = Integer.parseInt(scanner.nextLine());

            System.out.println("Enter doctor diploma ID: ");
            Section section = hospital.getSection(sectionId);
            section.listDoctors();
            int diplomaId = Integer.parseInt(scanner.nextLine());

            SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm");
            dateFormat.setLenient(false);
            Date date = null;

            boolean validRendezvous = false;
            while (!validRendezvous) {
                System.out.println("Enter desired rendezvous date (dd-MM-yyyy HH:mm): ");
                String dateStr = scanner.nextLine();
                try {
                    date = dateFormat.parse(dateStr);
                    validRendezvous = makeRandezvous(nationalId, hospitalId, sectionId, diplomaId, date);
                    if (!validRendezvous) {
                        System.out.println("Enter a different date since this date is not availabble.");
                    }
                } catch (Exception e) {
                    System.out.println("Make sure you use 'dd-MM-yyyy HH:mm' when entering date");
                }
            }

            saveTablesToDisc(filePath);
            System.out.println("Rendezvous added to CSR ");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    public boolean makeRandezvous( long patient_id, int hospital_id,
    		int section_id, int diploma_id, Date desiredDate ) {
    		Patient patient = patients.get(patient_id);
    		if( patient == null )
    		throw new IDException("The patient doesnt exist " + patient_id );
    		Hospital hospital = hospitals.get(hospital_id);
    		if( hospital == null )
    		throw new IDException("The hospital doesnt exist" + hospital_id   );
    		Section section = hospital.getSection(section_id);
    		if( section == null )
    		throw new IDException("The section doesnt exist " + section_id );
    		Doctor doctor = section.getDoctor(diploma_id);
    		if( doctor == null )
    		throw new IDException("The doctor doesnt exist " + diploma_id );
    		Schedule schedule = doctor.getSchedule();
    		if( schedule == null ) {
    		System.out.println("There ist a schedule assigned to this doctor");
    		return false;
    		}
    		boolean result = schedule.addRendezvous(patient, desiredDate);
    		if( result ) {
    		Rendezvous rend = new Rendezvous(patient, doctor, desiredDate);
    		rendezvous.add(rend);
    		 saveTablesToDisc(filePath); 
    		}
    		return result;
    		}

    public void listRendezvous() {
        if (rendezvous.isEmpty()) {
            System.out.println("No rendezvous found.");
        } else {
            System.out.println("List of Rendezvous:");
            for (Rendezvous r : rendezvous) {
                System.out.println(r.toString());
                saveTablesToDisc(filePath);
            }
        }
    }
    public void findRendezvou(Date date) {                             
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
        String targetDate = dateFormat.format(date);
        
        System.out.println("Rendezvous on " + targetDate + ":");          
        for (Rendezvous r : rendezvous) {
            String rendezvousDate = dateFormat.format(r.getDate());
            if (rendezvousDate.equals(targetDate)) {
                System.out.println(r);
            }
        }                                                           // kam ba overloading metoden
    }

    public void findRendezvou(int diplomaId) {
        System.out.println("Rendezvous for Doctor with Diploma ID: " + diplomaId);
        for (Rendezvous r : rendezvous) {
            if (r.getDoctor().getDiploma_id() == diplomaId) {
                System.out.println(r.getPatient()+" "+r.getDate());
            }
        }
    }

    public void findRendezvou(long nationalId) {
        System.out.println("Rendezvous for Patient with National ID: " + nationalId);
        for (Rendezvous r : rendezvous) {
            if (r.getPatient().getNational_id() == nationalId) {
                System.out.println(r);
            }
        }
    }
  
    public boolean removeRendezvou(long nationalId) {
        if (rendezvous.isEmpty()) {
            System.out.println("No rendezvous found.");
            return false;
        }

        var iterator = rendezvous.iterator();
        while (iterator.hasNext()) {
            Rendezvous r = iterator.next();
            if (r.getPatient().getNational_id() == nationalId) {
                iterator.remove();
                saveTablesToDisc(filePath);
                System.out.println("Rendezvous removed for patient: " + r.getPatient().getName());
                return true; 
            }
        }

        System.out.println("No rendezvous found for patient with ID: " + nationalId);
        return false;
    }

	public void showAllRendezvousByDoctor(int diploma_id) {
	    boolean found = false;
	    System.out.println("All rendezvous for Doctor :");
	    for (Rendezvous r : rendezvous) {
	        if (r.getDoctor().getDiploma_id()== diploma_id) {
	            System.out.println(r);
	            found = true;
	        }
	    }

	    if (!found) {
	        System.out.println("No rendezvous found for Doctor");
	    }
	}
	public void seeDoctorsAvailibilty() {
	    Scanner scanner = new Scanner(System.in);

	    System.out.println("Enter the diploma id of the doctor: ");
	    int diploma_id = scanner.nextInt();
	    scanner.nextLine(); 
	    showAllRendezvousByDoctor(diploma_id);
	}
	public void listDoctorsInSections() {
	    for (Hospital hospital : this.getHospitals().values()) {
	        System.out.println("\nDoctors in " + hospital.getName() + ":");
	        for (Section section : hospital.getSections()) {
	            System.out.println("  Section: " + section.getName());
	            section.listDoctors();
	        }
	    }
	}
	
	public void removeRendezvousByUser() {
	    Scanner scanner = new Scanner(System.in);

	    try {
	        System.out.println("Enter the national ID of the patient to remove rendezvous: ");
	        long nationalId = Long.parseLong(scanner.nextLine());

	        boolean success = removeRendezvou(nationalId);
	        if (success) {
	            System.out.println("Rendezvous removed successfully.");
	        } else {
	            System.out.println("No rendezvous found for the given patient ID.");
	        }
	    } catch (NumberFormatException e) {
	        System.out.println("Invalid input. Please enter a valid national ID.");
	       
	    }
	    
	}
	public void findRendezvouOfaDoctor(int diploma_id, Date date) {
	    SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
	    String targetDate = dateFormat.format(date);
	    boolean found = false;

	    System.out.println("Rendezvous for Doctor on " + targetDate + ":");
	    for (Rendezvous r : rendezvous) {
	        if (r.getDoctor().diploma_id == diploma_id) {
	            String rendezvousDate = dateFormat.format(r.getDate());
	            if (rendezvousDate.equals(targetDate)) {
	                System.out.println(r);
	                found = true;
	         }
	        }
	      }
	    if (!found) {
	        System.out.println("No rendezvous found for Doctor on " + targetDate);
	  }
	}


	
	public synchronized void saveTablesToDisc(String filePath) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filePath))) {
            out.writeObject(this); 
            System.out.println("Data saved successfully to " + filePath);
        } catch (Exception e) {
            System.out.println("Error while saving data: " + e.getMessage());
        }
    }
    public static CSR loadTablesFromDisc(String filePath) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filePath))) {
            CSR savedInfo = (CSR) in.readObject(); 
            System.out.println("Data loaded successfully from " + filePath);
            return savedInfo;
        } catch (Exception e) {
            System.out.println("Error while loading data: " + e.getMessage());
            return null;
        }
    }	
}
