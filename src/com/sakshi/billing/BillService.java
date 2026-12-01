package com.sakshi.billing;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BillService {
    private static final double DISCOUNT_THRESHOLD = 100.0;
    private static final double DISCOUNT_RATE = 0.10;

    private int nextBillId = 1;
    private final List<String> shopCategories = Arrays.asList(
            "Groceries", "Beverages", "Household");
    private final List<Item> shopItems = Arrays.asList(
            new Item("Rice", 60.0, "Groceries"),
            new Item("Milk", 50.0, "Beverages"),
            new Item("Soap", 30.0, "Household"),
            new Item("Coffee", 120.0, "Beverages"));

    public Bill createBill(int customerId) {
        return new Bill(nextBillId++, customerId);
    }

    public void viewItemCategories() {
        System.out.println("Shop items by category:");
        for (String category : shopCategories) {
            System.out.println(category + ":");
            for (Item item : shopItems) {
                if (item.getCategory().equals(category)) {
                    System.out.printf("  - %s | Price tag: Rs %.2f%n",
                            item.getName(), item.getPrice());
                }
            }
        }
    }

    public ArrayList<Item> createItems() {
        return new ArrayList<>(shopItems);
    }

    public double calculateTotalAmount(Bill bill) {
        if (bill == null) {
            return 0.0;
        }
        double total = 0.0;
        for (Item item : bill.getItems()) {
            total += item.getPrice();
        }
        return total;
    }

    public double calculateDiscountAmount(Bill bill) {
        double total = calculateTotalAmount(bill);
        if (total <= DISCOUNT_THRESHOLD) {
            return 0.0;
        }
        return Math.round(total * DISCOUNT_RATE * 100.0) / 100.0;
    }

    public double calculateFinalAmount(Bill bill) {
        double total = calculateTotalAmount(bill);
        return Math.round((total - calculateDiscountAmount(bill)) * 100.0) / 100.0;
    }
}
