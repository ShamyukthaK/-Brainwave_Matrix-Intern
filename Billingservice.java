package services;

 
import model.Bill;
import java.util.*;

public class Billingservice {
	    private List<Bill> bills = new ArrayList<>();

	    public void generateBill(int patientId, String service, double amount) {
	        Bill bill = new Bill(patientId, service, amount);
	        bills.add(bill);
	        System.out.println("✅ Bill generated for Patient ID " + patientId);
	    }

	    public void viewAllBills() {
	        if (bills.isEmpty()) {
	            System.out.println("❗ No billing records available.");
	        } else {
	            for (Bill bill : bills) {
	                System.out.println("-----------------------------");
	                bill.displayBill();
	            }
	        }
	    }

	    public void viewBillsByPatientId(int patientId) {
	        boolean found = false;
	        for (Bill bill : bills) {
	            if (bill.getPatientId() == patientId) {
	                bill.displayBill();
	                System.out.println("-----------------------------");
	                found = true;
	            }
	        }
	        if (!found) {
	            System.out.println("❗ No bills found for Patient ID " + patientId);
	        }
	    }
	}


