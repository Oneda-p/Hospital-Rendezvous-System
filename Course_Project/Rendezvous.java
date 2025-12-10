package Course_Project;

import java.util.Date;

public class Rendezvous implements java.io.Serializable {
	private static final long serialVersionUID = 1L;
    
	private Patient patient;
	private Doctor doctor;
	private Date date;


	public Rendezvous(Patient patient, Doctor doctor , Date date) {
		this.date = date;
		this.doctor = doctor;
		this.patient = patient;
	}

	public Patient getPatient() {
		return patient;
	}

	public void setPatient(Patient patient) {
		this.patient = patient;
	}

	public Doctor getDoctor() {
		return doctor;
	}

	public void setDoctor(Doctor doctor) {
		this.doctor = doctor;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}
	
	@Override
	public String toString() {
		return "Rendezvous : Patient " + patient + " | " + doctor + ", For " + date ;
	}
	
}