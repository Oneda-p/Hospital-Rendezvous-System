// MainGUI.java
package Course_Project;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class MainGUI {
    String filePath = System.getProperty("user.home") + "/Desktop/information.ser";
    private CSR clinic;

    public MainGUI(CSR clinic) {
        this.clinic = clinic;
        createGUI();
    }

    private void createGUI() {
        JFrame frame = new JFrame("Clinic Reservation System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 700);
        frame.setLocationRelativeTo(null);
        JPanel mainPanel = new JPanel(new BorderLayout());

        JPanel titlePanel = createTitlePanel();
        JPanel photoPanel = createPhotoPanel();
        JPanel buttonPanel = createButtonPanel();

        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(photoPanel, BorderLayout.WEST);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);

        frame.add(mainPanel);
        frame.setVisible(true);
    }

    private JPanel createTitlePanel() {
        JPanel titlePanel = new JPanel(new GridLayout(2, 1));
        titlePanel.setBackground(new Color(200, 100, 150));

        JLabel titleLabel = new JLabel("Clinic Reservation System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);

        JLabel clinicNameLabel = new JLabel(clinic.getClinicName(), SwingConstants.CENTER);
        clinicNameLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        clinicNameLabel.setForeground(Color.WHITE);

        titlePanel.add(titleLabel);
        titlePanel.add(clinicNameLabel);
        return titlePanel;
    }

    private JPanel createPhotoPanel() {
        JPanel photoPanel = new JPanel(new BorderLayout());
        photoPanel.setBackground(new Color(200, 200, 200));

        ImageIcon icon = new ImageIcon("C:\\Users\\Hp\\eclipse-workspace\\Course_Project\\src\\Course_Project\\123.jpeg");
        JLabel photoLabel = new JLabel(icon);
        photoPanel.add(photoLabel, BorderLayout.NORTH);
        return photoPanel;
    }

    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel(new GridLayout(4, 8, 10, 8));
        buttonPanel.setBackground(new Color(205, 200, 200));

        JButton registerPatientButton = new JButton("Register Patient");
        JButton createRendezvousButton = new JButton("Create Rendezvous");
        JButton showDoctorsButton = new JButton("Show Doctors by Sections");
        JButton listPatientsButton = new JButton("Show Patients");
        JButton showDoctorScheduleButton = new JButton("Show Doctor Schedule");
        JButton showAllRendezvousButton = new JButton("Show All Rendezvous in Hospital");
        JButton removePatientButton = new JButton("Remove Patient");
        JButton removeRendezvousButton = new JButton("Remove Rendezvous");

        registerPatientButton.addActionListener(e -> new PatientGUI(clinic));
        createRendezvousButton.addActionListener(e -> createRendezvousGUI());
        showDoctorsButton.addActionListener(e -> listDoctorsInSections());
        listPatientsButton.addActionListener(e -> listPatients());
        showDoctorScheduleButton.addActionListener(e -> showDoctorSchedule());
        showAllRendezvousButton.addActionListener(e -> showAllRendezvous());
        removePatientButton.addActionListener(e -> removePatientGUI());
        removeRendezvousButton.addActionListener(e -> removeRendezvousGUI());

        buttonPanel.add(registerPatientButton);
        buttonPanel.add(createRendezvousButton);
        buttonPanel.add(showDoctorsButton);
        buttonPanel.add(listPatientsButton);
        buttonPanel.add(showDoctorScheduleButton);
        buttonPanel.add(showAllRendezvousButton);
        buttonPanel.add(removePatientButton);
        buttonPanel.add(removeRendezvousButton);

        return buttonPanel;
    }

    private void createRendezvousGUI() {
        try {
            String patientIdStr = JOptionPane.showInputDialog("Enter patient national ID:");
            if (patientIdStr == null || patientIdStr.isEmpty()) return;
            long patientId = Long.parseLong(patientIdStr);

            Patient patient = clinic.getPatients().get(patientId);
            if (patient == null) {
                String patientName = JOptionPane.showInputDialog("Patient not found. Enter patient name to register:");
                if (patientName == null || patientName.isEmpty()) return;

                patient = new Patient(patientName, patientId);
                clinic.addPatient(patient);
                clinic.saveTablesToDisc(filePath);

                JOptionPane.showMessageDialog(null, "New patient registered successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
            }

            String hospitalList = "";
            for (Hospital h : clinic.getHospitals().values()) {
                hospitalList += h.getId() + " - " + h.getName() + "\n";
            }
            String hospitalInput = JOptionPane.showInputDialog("Select a hospital from the list below:\n" + hospitalList);
            if (hospitalInput == null || hospitalInput.isEmpty()) return;

            int hospitalId = Integer.parseInt(hospitalInput.split(" - ")[0]);
            Hospital hospital = clinic.getHospitals().get(hospitalId);

            String sectionList = "";
            for (Section s : hospital.getSections()) {
                sectionList += s.getId() + " - " + s.getName() + "\n";
            }
            String sectionInput = JOptionPane.showInputDialog("Select a section from the list below:\n" + sectionList);
            if (sectionInput == null || sectionInput.isEmpty()) return;

            int sectionId = Integer.parseInt(sectionInput.split(" - ")[0]);
            Section section = hospital.getSection(sectionId);

            String doctorList = "";
            for (Doctor d : section.getDoctors()) {
                doctorList += d.getDiploma_id() + " - " + d.getName() + "\n";
            }
            String doctorInput = JOptionPane.showInputDialog("Select a doctor from the list below:\n" + doctorList);
            if (doctorInput == null || doctorInput.isEmpty()) return;

            int diplomaId = Integer.parseInt(doctorInput.split(" - ")[0]);
            Doctor doctor = section.getDoctor(diplomaId);

            String dateStr = JOptionPane.showInputDialog("Enter rendezvous date (dd-MM-yyyy HH:mm):");
            if (dateStr == null || dateStr.isEmpty()) return;

            SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm");
            Date date = dateFormat.parse(dateStr);

            boolean success = doctor.getSchedule().addRendezvous(patient, date);
            clinic.saveTablesToDisc(filePath);

            if (success) {
                clinic.getRendezvous().add(new Rendezvous(patient, doctor, date));
                clinic.saveTablesToDisc(filePath);
                JOptionPane.showMessageDialog(null, "Rendezvous created successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Failed to create rendezvous. Doctor might be unavailable.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid number format. Please enter valid numbers.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "An error occurred. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showAllRendezvous() {
        try {
            String inputHospitalId = JOptionPane.showInputDialog("Enter the hospital ID to view rendezvous:");
            if (inputHospitalId == null || inputHospitalId.isEmpty()) return;

            int hospitalId = Integer.parseInt(inputHospitalId);
            Hospital hospital = clinic.getHospitals().get(hospitalId);
            if (hospital == null) {
                JOptionPane.showMessageDialog(null, "No hospital found with the given ID.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            StringBuilder info = new StringBuilder("Rendezvous in Hospital: " + hospital.getName() + "\n\n");
            boolean found = false;

            for (Section section : hospital.getSections()) {
                for (Doctor doctor : section.getDoctors()) {
                    for (Rendezvous r : clinic.getRendezvous()) {
                        if (r.getDoctor().equals(doctor)) {
                            info.append("- Date: ").append(new SimpleDateFormat("dd-MM-yyyy HH:mm").format(r.getDate()))
                         .append(" | Doctor: ").append(r.getDoctor().getName())
                          .append(" | Patient: ").append(r.getPatient().getName()).append("\n");
                            found = true;
                     }
                    }
                }
            }

            if (!found) {
                info.append("No rendezvous found for this hospital.");
            }

            JOptionPane.showMessageDialog(null, info.toString(), "Rendezvous in Hospital", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid hospital ID. Please enter a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void listDoctorsInSections() {
        StringBuilder info = new StringBuilder("Doctors by Sections:\n\n");
        for (Hospital hospital : clinic.getHospitals().values()) {
            info.append("Hospital: ").append(hospital.getName()).append("\n");
            for (Section section : hospital.getSections()) {
                info.append("  Section: ").append(section.getName()).append("\n");
                for (Doctor doctor : section.getDoctors()) {
                    info.append("    - ").append(doctor.getName())
                        .append(" (Diploma ID: ").append(doctor.getDiploma_id()).append(")\n");
                }
            }
        }
        JOptionPane.showMessageDialog(null, info.toString(), "Doctors by Sections", JOptionPane.INFORMATION_MESSAGE);
    }
 
    private void listPatients() {
        StringBuilder info = new StringBuilder("List of Patients:\n\n");
        if (clinic.getPatients().isEmpty()) {
            info.append("No patients found.");
        } else {
            for (Patient patient : clinic.getPatients().values()) {
                info.append("- ").append(patient.getName())
                    .append(" (ID: ").append(patient.getNational_id()).append(")\n");
            }
        }
        JOptionPane.showMessageDialog(null, info.toString(), "Patients", JOptionPane.INFORMATION_MESSAGE);
    }
    private void removePatientGUI() {
        try {
            String patientIdStr = JOptionPane.showInputDialog("Enter the national ID of the patient to remove:");
            if (patientIdStr == null || patientIdStr.isEmpty()) return;
            long nationalId = Long.parseLong(patientIdStr);

            boolean success = clinic.removePatient(nationalId);
            clinic.saveTablesToDisc(filePath);

            if (success) {
                JOptionPane.showMessageDialog(null, "Patient removed successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Patient not found.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid input. Please enter a valid national ID.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "An error occurred. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    private void removeRendezvousGUI() {
        try {
            String patientIdStr = JOptionPane.showInputDialog("Enter the national ID of the patient to remove rendezvous:");
            if (patientIdStr == null || patientIdStr.isEmpty()) return;
            long nationalId = Long.parseLong(patientIdStr);

            boolean success = clinic.removeRendezvou(nationalId);
            clinic.saveTablesToDisc(filePath);

            if (success) {
                JOptionPane.showMessageDialog(null, "Rendezvous removed successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "No rendezvous found for the given patient ID.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid input. Please enter a valid national ID.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "An error occurred. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void showDoctorSchedule() {
        try {
            String input = JOptionPane.showInputDialog("Enter doctor's name:");
            if (input == null || input.isEmpty()) return;

            String doctorName = input.trim();
            StringBuilder info = new StringBuilder("Schedule for Doctor: " + doctorName + "\n\n");
            boolean found = false;

            for (Rendezvous r : clinic.getRendezvous()) {
                if (r.getDoctor().getName().equalsIgnoreCase(doctorName)) {
                    info.append("- Date: ")
                        .append(new SimpleDateFormat("dd-MM-yyyy HH:mm").format(r.getDate()))
                        .append(" | Patient: ").append(r.getPatient().getName()).append("\n");
                    found = true;
                }
            }

            if (!found) {
                info.append("No rendezvous found for this doctor.");
            }

            JOptionPane.showMessageDialog(null, info.toString(), "Doctor Schedule", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error fetching schedule. Please try again.\n" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

}
