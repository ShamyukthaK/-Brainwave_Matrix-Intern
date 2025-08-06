package services;
import model.Patient;
import java.util.*;
public class PatientService {
	 private Map<Integer, Patient> patients = new HashMap<>();
	    private int idCounter = 1;

	    public void registerPatient(String name, int age, String gender, String contact) {
	        Patient p = new Patient(idCounter, name, age, gender, contact);
	        patients.put(idCounter, p);
	        System.out.println("✅ Patient Registered Successfully with ID: " + idCounter);
	        idCounter++;
	    }

	    public void listAllPatients() {
	        if (patients.isEmpty()) {
	            System.out.println("❗ No patients registered.");
	        } else {
	            for (Patient p : patients.values()) {
	                System.out.println("-----------------------------");
	                p.displayDetails();
	            }
	        }
	    }

	    public boolean isValidPatientId(int id) {
	        return patients.containsKey(id);
	    }

}
