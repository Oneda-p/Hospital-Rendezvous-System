package Course_Project;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

import java.util.Calendar;
import java.util.Date;

public class TestSchedule {
    private Schedule schedule;
    private Doctor doctor;
    private Patient patient1, patient2;

    @Before
    public void setUp() {
        
        doctor = new Doctor("Murat", 12345, 12345, 60); 
        schedule = new Schedule(doctor);
        patient1 = new Patient("Oneda", 123456789);
        patient2 = new Patient("Edona", 987654321);
    }

    @Test
    public void testAddRendezvousWithinWorkingHours() {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_YEAR, 2);
        cal.set(Calendar.HOUR_OF_DAY, 10);
        cal.set(Calendar.MINUTE, 0);
        Date date = cal.getTime();

        boolean result = schedule.addRendezvous(patient1, date);
        assertTrue(result);
    }

    @Test
    public void testAddRendezvousFailDueToDuplicate() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.HOUR_OF_DAY, 10); 
        cal.set(Calendar.MINUTE, 0);
        Date date = cal.getTime();

        schedule.addRendezvous(patient1, date); 
        boolean result = schedule.addRendezvous(patient1, date); 
        assertFalse(result); 
    }


    @Test
    public void testAddRendezvousFailDueToWorkingHours() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.HOUR_OF_DAY, 18); 
        cal.set(Calendar.MINUTE, 0);
        Date date = cal.getTime();

        boolean result = schedule.addRendezvous(patient1, date);
        assertFalse(result); 
    }

    @Test
    public void testAddRendezvousFailDueToLunchBreak() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.HOUR_OF_DAY, 12); 
        cal.set(Calendar.MINUTE, 0);
        Date date = cal.getTime();

        boolean result = schedule.addRendezvous(patient1, date);
        assertFalse(result); 
    }

    @Test
    public void testAddRendezvousFailDueToDateLimit() {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_YEAR, 15); 
        cal.set(Calendar.HOUR_OF_DAY, 10);
        cal.set(Calendar.MINUTE, 0);
        Date date = cal.getTime();

        boolean result = schedule.addRendezvous(patient1, date);
        assertFalse(result); 
    }
    @Test
    public void testAddRendezvousDuey() {
  
        Calendar cal1 = Calendar.getInstance();
        cal1.add(Calendar.DAY_OF_YEAR, 2);
        cal1.set(Calendar.HOUR_OF_DAY, 10); 
        cal1.set(Calendar.MINUTE, 0);
        Date date1 = cal1.getTime();

     
        Calendar cal2 = Calendar.getInstance();
        cal2.add(Calendar.DAY_OF_YEAR, 2); 
        cal2.set(Calendar.HOUR_OF_DAY, 10);
        cal2.set(Calendar.MINUTE, 30); 
        Date date2 = cal2.getTime();

        boolean result1 = schedule.addRendezvous(patient1, date1);
        boolean result2 = schedule.addRendezvous(patient2, date2);
        assertTrue(result1);  
        assertFalse(result2); 
    }

}
