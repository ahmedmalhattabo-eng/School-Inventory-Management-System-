/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package schoolinventor;
/**
 *
 * @author G.B
 */
// File: Item.java


public abstract class Item {
    private String name;
    private String code;
    private int quantity;
    private String description;

    public Item(String name, String code, int quantity, String description) {
        this.name = name;
        this.code = code;
        this.quantity = quantity;
        this.description = description;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public void increaseQuantity(int amount) { if (amount > 0) this.quantity += amount; }
    public void decreaseQuantity(int amount) { if (amount > 0 && this.quantity - amount >= 0) this.quantity -= amount; }

    public abstract String getDetails();

    @Override
    public String toString() { return getDetails(); }
}

class Stationery extends Item {
    private String category;
    private boolean fragile;

    public Stationery(String name, String code, int quantity, String description, String category, boolean fragile) {
        super(name, code, quantity, description);
        this.category = category;
        this.fragile = fragile;
    }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public boolean isFragile() { return fragile; }
    public void setFragile(boolean fragile) { this.fragile = fragile; }

    @Override
    public String getDetails() {
        return "Stationery | Name: " + getName() + " | Code: " + getCode() + " | Qty: " + getQuantity()
                + " | Cat: " + category + " | Fragile: " + fragile;
    }
}

class Book extends Item {
    private String author;
    private String subject;

    public Book(String name, String code, int quantity, String description, String author, String subject) {
        super(name, code, quantity, description);
        this.author = author;
        this.subject = subject;
    }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    @Override
    public String getDetails() {
        return "Book      | Title: " + getName() + " | Code: " + getCode() + " | Qty: " + getQuantity()
                + " | Author: " + author + " | Subject: " + subject;
    }
}
