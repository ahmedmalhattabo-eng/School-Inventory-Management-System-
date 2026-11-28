/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package schoolinventor;

/**
 *
 * @author G.B
 */
// File: InventoryManager.java


import java.util.ArrayList;
import java.util.List;

public class InventoryManager {
    private List<Item> items;

    public InventoryManager() {
        items = new ArrayList<>();
    }

    public void addItem(Item item) {
        if (item != null) {
            items.add(item);
        }
    }

    public boolean removeByCode(String code) {
        return items.removeIf(i -> i.getCode().equalsIgnoreCase(code));
    }

    public Item findByCode(String code) {
        for (Item i : items) {
            if (i.getCode().equalsIgnoreCase(code)) {
                return i;
            }
        }
        return null;
    }

    public List<Item> searchByName(String name) {
        List<Item> result = new ArrayList<>();
        for (Item i : items) {
            if (i.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(i);
            }
        }
        return result;
    }

    public void updateQuantity(String code, int amount, boolean increase) {
        Item i = findByCode(code);
        if (i != null) {
            if (increase) i.increaseQuantity(amount);
            else i.decreaseQuantity(amount);
        }
    }

    public void listAll() {
        if (items.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }
        for (Item i : items) {
            System.out.println(i);
        }
    }

    public int count() {
        return items.size();
    }

    public void summary() {
        System.out.println("Inventory summary:");
        System.out.println("Total types: " + count());
        int totalQty = 0;
        for (Item i : items) totalQty += i.getQuantity();
        System.out.println("Total quantity across all items: " + totalQty);
    }
}
