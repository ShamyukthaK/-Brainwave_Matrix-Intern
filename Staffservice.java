package services;
import model.Staff;
import java.util.*;
public class Staffservice {
	private Map<Integer, Staff> staffMap = new HashMap<>();
    private int idCounter = 1;

    public void addStaff(String name, String role) {
        Staff staff = new Staff(idCounter, name, role);
        staffMap.put(idCounter, staff);
        System.out.println("✅ Staff Added Successfully with ID: " + idCounter);
        idCounter++;
    }

    public void listAllStaff() {
        if (staffMap.isEmpty()) {
            System.out.println("❗ No staff registered.");
        } else {
            for (Staff staff : staffMap.values()) {
                System.out.println("-----------------------------");
                staff.displayDetails();
            }
        }
    }

    public boolean isValidStaffId(int id) {
        return staffMap.containsKey(id);
    }

}
