/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package schoolinventor;

/**
 *
 * @author G.B
 */



// File: Main.java


import java.util.Scanner;

public class Main {
    private static final String STUDENT_FULL_NAME = "YOUR_FULL_NAME";

    public static void main(String[] args) {
        printHeader();
        InventoryManager manager = new InventoryManager();
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("School Inventory Menu");
            System.out.println("1 - Add stationery");
            System.out.println("2 - Add book");
            System.out.println("3 - Remove item by code");
            System.out.println("4 - Search by name");
            System.out.println("5 - Increase quantity");
            System.out.println("6 - Decrease quantity");
            System.out.println("7 - List all items");
            System.out.println("0 - Exit");
            System.out.print("Choice: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
            }

            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String n1 = sc.nextLine();
                    System.out.print("Code: ");
                    String c1 = sc.nextLine();
                    System.out.print("Qty: ");
                    int q1 = Integer.parseInt(sc.nextLine());
                    System.out.print("Category: ");
                    String cat = sc.nextLine();
                    System.out.print("Fragile (true/false): ");
                    boolean f = Boolean.parseBoolean(sc.nextLine());
                    manager.addItem(new Stationery(n1, c1, q1, "", cat, f));
                    break;
                case 2:
                    System.out.print("Title: ");
                    String t = sc.nextLine();
                    System.out.print("Code: ");
                    String cb = sc.nextLine();
                    System.out.print("Qty: ");
                    int qb = Integer.parseInt(sc.nextLine());
                    System.out.print("Author: ");
                    String auth = sc.nextLine();
                    System.out.print("Subject: ");
                    String subj = sc.nextLine();
                    manager.addItem(new Book(t, cb, qb, "", auth, subj));
                    break;
                case 3:
                    System.out.print("Code to remove: ");
                    String rc = sc.nextLine();
                    System.out.println(manager.removeByCode(rc) ? "Removed" : "Not found");
                    break;
                case 4:
                    System.out.print("Name fragment: ");
                    String sn = sc.nextLine();
                    for (Item it : manager.searchByName(sn)) {
                        System.out.println(it);
                    }
                    break;
                case 5:
                    System.out.print("Code: ");
                    String uc = sc.nextLine();
                    System.out.print("Amount: ");
                    int ua = Integer.parseInt(sc.nextLine());
                    manager.updateQuantity(uc, ua, true);
                    break;
                case 6:
                    System.out.print("Code: ");
                    String dc = sc.nextLine();
                    System.out.print("Amount: ");
                    int da = Integer.parseInt(sc.nextLine());
                    manager.updateQuantity(dc, da, false);
                    break;
                case 7:
                    manager.listAll();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }

        sc.close();
        System.out.println("Goodbye from " + STUDENT_FULL_NAME);
    }

    private static void printHeader() {
        System.out.println("Welcome to School Inventory System");
    }
}
