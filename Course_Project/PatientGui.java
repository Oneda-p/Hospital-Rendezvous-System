package Course_Project;

import javax.swing.*;
import java.awt.*;

class PatientGUI {
 private CSR clinic;

 public PatientGUI(CSR clinic) {
     this.clinic = clinic;
     createGUI();
 }

 private void createGUI() {
     JFrame frame = new JFrame("Add Patient");
     frame.setSize(400, 300);
     frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
     
     JPanel panel = new JPanel();
     panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
     panel.setBackground(new Color(173, 216, 230));

     JLabel text = new JLabel("Enter the information of the patient :", SwingConstants.CENTER);
     text.setAlignmentX(Component.CENTER_ALIGNMENT);
     panel.add(text);

     JTextField nameBox = new JTextField();
     nameBox.setMaximumSize(new Dimension(200, 45));
     nameBox.setAlignmentX(Component.CENTER_ALIGNMENT);
     nameBox.setBorder(BorderFactory.createTitledBorder("Patient Name"));
     panel.add(nameBox);

     JTextField idBox = new JTextField();
     idBox.setMaximumSize(new Dimension(200, 45));
     idBox.setAlignmentX(Component.CENTER_ALIGNMENT);
     idBox.setBorder(BorderFactory.createTitledBorder("National ID"));
     panel.add(idBox);

     JButton registerButton = new JButton("Register Patient");
     registerButton.setAlignmentX(Component.CENTER_ALIGNMENT);
     registerButton.addActionListener(e -> registerPatient(nameBox.getText().trim(), idBox.getText().trim()));
     panel.add(registerButton);

     frame.add(panel);
     frame.setVisible(true);
 }

 private void registerPatient(String name, String id) {
     if (name.isEmpty() || id.isEmpty()) {
         JOptionPane.showMessageDialog(null, "Please fill in all fields.", "Input Error", JOptionPane.ERROR_MESSAGE);
         return;
     }

     try {
         long patient_id = Long.parseLong(id);
         Patient registredPatient = clinic.getPatients().get(patient_id);

         if (registredPatient != null) {
             JOptionPane.showMessageDialog(null, "Patient already registered: " + registredPatient.getName(), "Info", JOptionPane.INFORMATION_MESSAGE);
         } else {
             Patient newPatient = new Patient(name, patient_id);
             clinic.addPatient(newPatient);
             JOptionPane.showMessageDialog(null, "Patient registered successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
         }
     } catch (NumberFormatException ex) {
         JOptionPane.showMessageDialog(null, "Invalid National ID. Please enter a numeric value.", "Error", JOptionPane.ERROR_MESSAGE);
     } catch (Exception ex) {
         JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
     }
 }
}
