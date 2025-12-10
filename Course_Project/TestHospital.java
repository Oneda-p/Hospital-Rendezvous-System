package Course_Project;


import org.junit.Before;
import org.junit.Test;

import junit.framework.TestCase;

public class TestHospital extends TestCase{

	private Hospital hospital;
	private Section section1, section2;
	@Before 
	public void setUp(){
		hospital = new Hospital("North Hospital",1234);
		section1 = new Section("Dermatology", 123, hospital);
		section2 = new Section("Cardiology", 456, hospital);
		
	}

    @Test
    public void testAddSection() {
        try {
            assertTrue(hospital.addSection(section1));
            assertTrue(hospital.addSection(section2));
        } catch (DuplicateInfoExcpetion e) {
            fail("Exception should not have been thrown for unique sections");
        }
    }
    

   
    @Test
    public void testDuplicateSection() {
        try {
            hospital.addSection(section1);
            hospital.addSection(section1); 
            fail("DuplicateInfoException was not thrown");
        } catch (DuplicateInfoExcpetion e) {
            assertEquals("Section with the same ID already exists.", e.getMessage());
        }
        

     
    }
    
    @Test
    public void testGetSection() {
        hospital.addSection(section1);
    	assertNotNull(hospital.getSection(123));
    }
    

}
