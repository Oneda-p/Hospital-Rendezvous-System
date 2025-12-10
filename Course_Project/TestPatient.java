package Course_Project;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class TestPatient {

    private Patient patient;

    @Before
    public void setUp() {
        patient = new Patient("Oneda", 123456);
    }

    @Test
    public void testGetName() {
        assertEquals("Oneda", patient.getName());
    }

    @Test
    public void testGetNationalId() {
        assertEquals(123456L, patient.getNational_id());
    }

 
}
