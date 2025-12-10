package Course_Project;

import java.util.*;
import java.text.SimpleDateFormat;

public class Schedule implements java.io.Serializable {
    private static final long serialVersionUID = 1L;

    private LinkedList<Rendezvous> sessions;
    private HashMap<String, Integer> rendezvousPerDate;
    private int maxPatientsPerDay; 
    private Doctor doctor;
    
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm");
    private static final int START_HOUR = 9;
    private static final int END_HOUR = 17;
    private static final int LUNCH_START = 12;
    private static final int LUNCH_END = 13;
	String filePath = System.getProperty("user.home") + "/Desktop/information.ser";
  
	public Schedule(Doctor doctor) {
        this.sessions = new LinkedList<>();
        this.rendezvousPerDate = new HashMap<>();
        setDoctor(doctor);
        updateMaxPatientsPerDay();
    }
	
    public void setDoctor(Doctor doctor) {
        if (this.doctor == null) {
            this.doctor = doctor;
            updateMaxPatientsPerDay(); 
        } else {
            throw new DuplicateInfoExcpetion("This schedule already has a doctor");
        }
    }
    public Doctor getDoctor() {
        return doctor;
    }
    private void updateMaxPatientsPerDay() {
        int visitDuration = doctor.getVisitDuration();
        int totalWorkingMinutes = (END_HOUR - START_HOUR - (LUNCH_END - LUNCH_START)) * 60; 
        this.maxPatientsPerDay = totalWorkingMinutes / visitDuration;
    }

    public int getMaxPatientsPerDay() {
        return maxPatientsPerDay;
    }
    
    private boolean isDateWithinTwoWeeks(Date date) {
        Calendar now = Calendar.getInstance();
        Calendar twoWeeksLater = Calendar.getInstance();
        twoWeeksLater.add(Calendar.DAY_OF_YEAR, 14);
        if (date.before(now.getTime()) || date.after(twoWeeksLater.getTime())) {
            System.out.println("The rendezvous should be within 2 weeks.");
            return false;
        }
        return true;
    }
    private boolean isWithinWorkingHours(Date date) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        int hour = cal.get(Calendar.HOUR_OF_DAY);
        if (hour < START_HOUR || hour >= END_HOUR || (hour >= LUNCH_START && hour < LUNCH_END)) {
            System.out.println("Doctor works only between 9-12 and 13-17.");
            return false;
        }
        return true;
    }

    private boolean isFarEnough(Date newDate) {
        for (Rendezvous r : sessions) {
            Date existingDate = r.getDate();
            int visitDuration = doctor.getVisitDuration();
            long diferenca = Math.abs((newDate.getTime() - existingDate.getTime()) / (60 * 1000));
            
            if (diferenca < visitDuration) {
                System.out.println("The rendezvous is too close to another rendezvous. Minimum gap: " + visitDuration + " minutes.");
                return false;
            }
        }
        return true;
    }

    private String getDateK(Date date) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        return cal.get(Calendar.YEAR) + "-" + cal.get(Calendar.DAY_OF_YEAR);
    }
    private boolean doesRendezvouExist(Patient patient, Date date) {
        for (Rendezvous r : sessions) {
            if (r.getPatient().equals(patient) && r.getDate().equals(date)) {
                System.out.println("There has already registred a rendezvou with this information.");
                return false;
            }
        }
        return true;
    }
    public void displaySchedule() {
        System.out.println("Rendezvous schedule :");
        for (Map.Entry<String, Integer> entry : rendezvousPerDate.entrySet()) {
            System.out.println("Date: " + entry.getKey() + ", The rendezvous count : " + entry.getValue());
        }
    }

    public void displayAllRendezvous() {
        System.out.println("Rendezvous for doctor :"+doctor.getName());
        for (Rendezvous r : sessions) {
            System.out.println(r.getDate()+" with patient : "+r.getPatient().getName());
        }
    }
    public void displayPatientCountForDate(Date date) {
        String dateKey = getDateK(date);
        int currentCount = rendezvousPerDate.getOrDefault(dateKey, 0);
        int availableSlots = maxPatientsPerDay - currentCount;

        System.out.println("Date: " + dateFormat.format(date));
        System.out.println("Number of patients: " + currentCount);
        System.out.println("Available slots: " + availableSlots);
    }
   
    public boolean addRendezvous(Patient patient, Date date) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        
        if (!isDateWithinTwoWeeks(date)) return false;
        if (!isWithinWorkingHours(date)) return false;

        String dateK = getDateK(date);
        int currentCount = rendezvousPerDate.getOrDefault(dateK, 0);
        if (currentCount >= maxPatientsPerDay) {
            System.out.println("The doctor schedule is full and he has reached the maximum patient number.");
            return false;
        }

        if (!doesRendezvouExist(patient, date)) return false;
        if (!isFarEnough(date)) return false;
        Rendezvous newRendezvous = new Rendezvous(patient, this.doctor, date);
        sessions.add(newRendezvous);
        rendezvousPerDate.put(dateK, currentCount + 1);
        System.out.println("The rendezvou in made succesfully on : " + dateFormat.format(date));
        return true;
    }
}

