package Course_Project;

import java.util.LinkedList;

public class Section implements java.io.Serializable {
    private static final long serialVersionUID = 1L;

    private final int id;
    private String name;
    private LinkedList<Doctor> doctors;
    private Hospital hospital;

    public Section(String name, int id, Hospital hospital) {
        this.name = name;
        this.id = id;
        this.hospital = hospital;
        doctors = new LinkedList<>();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Hospital getHospital() {
        return hospital;
    }

  
    public boolean addDoctor(Doctor doctor) throws DuplicateInfoExcpetion {
        if (containsDoctor(doctor)) {
            throw new DuplicateInfoExcpetion("A doctor with the same diploma ID already exists in this section.");
        }
        doctors.add(doctor);
        return true;
    }

    public boolean containsDoctor(Doctor doctor) {
        for (Doctor d : doctors) {
            if (d.getDiploma_id() == doctor.getDiploma_id()) {
                return true;
            }
        }
        return false;
    }

    public Doctor getDoctor(int diploma_id) {
        for (Doctor doctor : doctors) {
            if (doctor.getDiploma_id() == diploma_id) {
                return doctor; 
            }
        }
        return null; 
    }

    public LinkedList<Doctor> getDoctors() {
		return doctors;
	}

	public void listDoctors() {
        if (doctors.isEmpty()) {
            System.out.println("This section doesn't have any doctor.");
        } else {
            System.out.println("Doctors in section " + name + " (Hospital: " + hospital.getName() + "):");
            for (Doctor doctor : doctors) {
                System.out.println(doctor);
            }
        }
    }
}
