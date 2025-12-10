package Course_Project;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

import java.util.LinkedList;

public class TestSection {
    private Section section;
    private Hospital hospital;
    private Doctor doctor1, doctor2, doctor3;

    @Before
    public void setUp() {
        hospital = new Hospital("North Hospital", 2002);
        section = new Section("Cardiology", 1, hospital);

        doctor1 = new Doctor("Oneda", 12345, 101, 30);
        doctor2 = new Doctor("Edona", 456789, 102, 30); 
        doctor3 = new Doctor("Murat", 11111, 101, 50); 
    }

    @Test
    public void testAddDoctor() throws DuplicateInfoExcpetion {
        assertTrue(section.addDoctor(doctor1));
        assertTrue(section.addDoctor(doctor2));

        LinkedList<Doctor> doctors = section.getDoctors();
        assertEquals(2, doctors.size());
        assertTrue(doctors.contains(doctor1));
        assertTrue(doctors.contains(doctor2));
    }

    @Test(expected = DuplicateInfoExcpetion.class)
    public void testAddDuplicateDoctor() throws DuplicateInfoExcpetion {
        section.addDoctor(doctor1);
        section.addDoctor(doctor3); 
    }

    @Test
    public void testContainsDoctor() throws DuplicateInfoExcpetion {
        section.addDoctor(doctor1);
        assertTrue(section.containsDoctor(doctor1));
        assertFalse(section.containsDoctor(doctor2));

    }

    @Test
    public void testGetDoctor() throws DuplicateInfoExcpetion {
        section.addDoctor(doctor1);
        section.addDoctor(doctor2);

        assertEquals(doctor1, section.getDoctor(101));
        assertEquals(doctor2, section.getDoctor(102));
        assertNull(section.getDoctor(000));
    }

  
}