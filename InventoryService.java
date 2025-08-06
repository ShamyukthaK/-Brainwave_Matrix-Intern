package services;
import model.InventoryItem;
import java.util.*;

public class InventoryService {
	private List<InventoryItem> items = new ArrayList<>();

    public void addItem(String itemName, int quantity) {
        InventoryItem item = new InventoryItem(itemName, quantity);
        items.add(item);
        System.out.println("✅ Inventory item added: " + itemName);
    }

    public void listAllItems() {
        if (items.isEmpty()) {
            System.out.println("❗ No inventory items found.");
        } else {
            for (InventoryItem item : items) {
                System.out.println("-----------------------------");
                item.displayItem();
            }
        }
    }

}
