package services;

import model.Appointment;
import java.util.*;

public class Appointmentservice {
    private List<Appointment> appointments = new ArrayList<>();

    public void scheduleAppointment(int patientId, int staffId, String dateTime) {
        Appointment appt = new Appointment(patientId, staffId, dateTime);
        appointments.add(appt);
        System.out.println("✅ Appointment scheduled for Patient ID " + patientId + " with Staff ID " + staffId);
    }

    public void listAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("❗ No appointments found.");
        } else {
            for (Appointment appt : appointments) {
                System.out.println("-----------------------------");
                appt.displayAppointment();
            }
        }
    }
}


