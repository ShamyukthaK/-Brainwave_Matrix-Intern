package services;

import model.EHR;
import java.util.*;

public class EHRService {
    private List<EHR> records = new ArrayList<>();

    public void addRecord(int patientId, String description, String result) {
        EHR record = new EHR(patientId, description, result);
        records.add(record);
        System.out.println("✅ Health record added for Patient ID " + patientId);
    }

    public void viewRecordsByPatient(int patientId) {
        boolean found = false;
        for (EHR record : records) {
            if (record.getPatientId() == patientId) {
                System.out.println("-----------------------------");
                record.displayEHR();
                found = true;
            }
        }
        if (!found) {
            System.out.println("❗ No records found for Patient ID " + patientId);
        }
    }

    public void viewAllRecords() {
        if (records.isEmpty()) {
            System.out.println("❗ No health records available.");
        } else {
            for (EHR record : records) {
                System.out.println("-----------------------------");
                record.displayEHR();
            }
        }
    }
}
