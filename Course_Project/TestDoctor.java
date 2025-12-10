package Course_Project;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class TestDoctor {

    private Doctor doctor;

    @Before
    public void setUp() {
        doctor = new Doctor("Oneda", 123456, 123, 20);
    }

    @Test
    public void testGetName() {
        assertEquals("Oneda", doctor.getName());
    }

    @Test
    public void testGetNationalId() {
        assertEquals(123456, doctor.getNational_id());
    }

    @Test
    public void testGetDiplomaId() {
        assertEquals(123, doctor.getDiploma_id());
    }

    @Test
    public void testGetVisitDuration() {
        assertEquals(20, doctor.getVisitDuration());
    }



 
}
