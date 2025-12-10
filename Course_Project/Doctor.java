package Course_Project;

public class Doctor extends Person implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    public final int diploma_id;
    private Schedule schedule; 
    private int visitDuration; 

    public Doctor(String name, long national_id, int diploma_id, int visitDuration) {
        super(name, national_id);
        this.diploma_id = diploma_id;
        this.visitDuration = visitDuration;
        this.schedule = new Schedule(this);
    }
    public Schedule getSchedule() {
        return schedule; 
    }

    public int getVisitDuration() {
        return visitDuration;
    }

    public int getDiploma_id() {
        return diploma_id;
    }

    
    @Override
    public String toString() {
        return "Doctor Name: " + super.getName() + ", Diploma ID: " + diploma_id +
               ", Visit Duration: " + visitDuration + " minutes";
    }
}
