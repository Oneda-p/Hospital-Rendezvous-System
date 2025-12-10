package Course_Project;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class TestPerson {

    private Person person;

    @Before
    public void setUp() {
        person = new Person("Oneda", 123456);
    }

    @Test
    public void testGetName() {
        assertEquals("Oneda", person.getName());
    }

    @Test
    public void testGetNationalId() {
        assertEquals(123456L, person.getNational_id());
    }

 
}