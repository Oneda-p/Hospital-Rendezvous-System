package Course_Project;

import org.junit.Before;
import org.junit.Test;

import java.text.SimpleDateFormat;
import java.util.Date;

import static org.junit.Assert.*;

public class TestCSR {  //in my project when I run Test class for csr it changes the data on the ser.file 
    private CSR csr;
    private Patient patient1;
    private Hospital hospital;
    private Section section;
    private Doctor doctor;

    @Before
    public void setUp() {
        csr = new CSR("Clinic");
        patient1 = new Patient("Oneda", 123456789);
        hospital = new Hospital("Hospital", 1);
        section = new Section("Cardiology", 1234, hospital);
        doctor = new Doctor("Murat", 12345, 12345, 60);
        section.addDoctor(doctor);
        hospital.addSection(section);
    }

    @Test
    public void testAddPatient() {
        assertTrue(csr.addPatient(patient1));
        assertFalse(csr.addPatient(patient1));
    }

    @Test
    public void testRemovePatient() {
        csr.addPatient(patient1);
        assertTrue(csr.removePatient(patient1.getNational_id()));
        assertFalse(csr.removePatient(patient1.getNational_id()));
    }

    @Test
    public void testAddHospital() throws IDException {
        assertTrue(csr.addHospital(hospital));
        assertFalse(csr.addHospital(hospital));
    }

    @Test
    public void testCreateRendezvous() {
        try {
            csr.addPatient(patient1);
            csr.addHospital(hospital);
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm");
            Date rendezvousDate = dateFormat.parse("25-01-2025 10:00");
            assertTrue(csr.makeRandezvous(patient1.getNational_id(), hospital.getId(), section.getId(), doctor.getDiploma_id(), rendezvousDate));
        } catch (Exception e) {
            fail();
        }
    }

    @Test
    public void testRemoveRendezvousByPatientId() {
        try {
            csr.addPatient(patient1);
            csr.addHospital(hospital);
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm");
            Date rendezvousDate = dateFormat.parse("25-01-2025 10:00");
            csr.makeRandezvous(patient1.getNational_id(), hospital.getId(), section.getId(), doctor.getDiploma_id(), rendezvousDate);
            assertTrue(csr.removeRendezvou(patient1.getNational_id()));
            assertFalse(csr.removeRendezvou(patient1.getNational_id()));
        } catch (Exception e) {
            fail();
        }
    }



}
