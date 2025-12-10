package Course_Project;

import static org.junit.Assert.*;


import org.junit.Before;
import org.junit.Test;

import java.util.Calendar;
import java.util.Date;

public class TestRendezvous {
    private Rendezvous rendezvous1;
    private Patient patient1;
    private Doctor doctor1;
    private Date date1;
   
   
	
	@Before
     public void setUp() {
        patient1 = new Patient("Oneda", 12345);
        doctor1 = new Doctor("Murat", 1234567 ,101, 40);
        
       
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_YEAR, 2);
        cal.set(Calendar.HOUR_OF_DAY, 10);
        cal.set(Calendar.MINUTE, 0);
        Date date1 = cal.getTime();
        rendezvous1 = new Rendezvous(patient1, doctor1, date1);
      
    }

  
    @Test
    public void testSetters() {
        rendezvous1.setPatient(patient1);
        rendezvous1.setDoctor(doctor1);
        rendezvous1.setDate(date1);

        assertEquals(patient1, rendezvous1.getPatient());
        assertEquals(doctor1, rendezvous1.getDoctor());
        assertEquals(date1, rendezvous1.getDate());
    }
}
