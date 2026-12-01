package com.sakshi.billing;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Optional;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BillService billService = new BillService();
        HashMap<Integer, Bill> billMap = new HashMap<>();
        FileStorage fileStorage = new FileStorage();
        boolean isRunning = true;

        while (isRunning) {
            System.out.println("\n===== Welcome to Smart Billing System =====");
            System.out.print("Enter your customer ID: ");
            int customerId = scanner.nextInt();

            System.out.println("1. Create a new bill");
            System.out.println("2. View previous bill");
            System.out.println("3. View item categories");
            System.out.println("4. Add items to the bill");
            System.out.println("5. Calculate the total bill amount");
            System.out.println("6. Save and exit");
            System.out.print("Please enter your option: ");

            int option = scanner.nextInt();
            switch (option) {
                case 1:
                    Bill newBill = billService.createBill(customerId);
                    billMap.put(customerId, newBill);
                    System.out.println("New bill created for Customer ID: " + customerId);
                    break;
                case 2:
                    viewPreviousBills(billMap, customerId);
                    break;
                case 3:
                    billService.viewItemCategories();
                    break;
                case 4:
                    addItemsToBill(billService, billMap, customerId, scanner);
                    break;
                case 5:
                    Optional<Bill> billToCalculate = Optional.ofNullable(billMap.get(customerId));
                    if (billToCalculate.isPresent()) {
                        Bill bill = billToCalculate.get();
                        double subtotal = billService.calculateTotalAmount(bill);
                        double discount = billService.calculateDiscountAmount(bill);
                        double finalAmount = billService.calculateFinalAmount(bill);
                        System.out.printf("Subtotal: Rs %.2f%n", subtotal);
                        System.out.printf("Discount (10%%, bills above Rs 100): Rs %.2f%n",
                                discount);
                        System.out.printf("Amount due for Customer ID %d: Rs %.2f%n",
                                customerId, finalAmount);
                    } else {
                        System.out.println("No existing bill found for Customer ID: " + customerId);
                    }
                    break;
                case 6:
                    fileStorage.saveBillsToFile(billMap);
                    System.out.println("Bills saved. Exiting the billing system.");
                    isRunning = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        scanner.close();
    }

    private static void displayBillDetails(Bill bill) {
        System.out.println("Bill ID: " + bill.getBillId());
        System.out.println("Customer ID: " + bill.getCustomerId());
        System.out.println("Items in the bill:");
        for (Item item : bill.getItems()) {
            System.out.printf("- %s | Price tag: Rs %.2f%n",
                    item.getName(), item.getPrice());
        }
    }

    private static void viewPreviousBills(HashMap<Integer, Bill> billMap, int customerId) {
        Optional<Bill> existingBill = Optional.ofNullable(billMap.get(customerId));
        if (existingBill.isPresent()) {
            displayBillDetails(existingBill.get());
        } else {
            System.out.println("No previous bills found for Customer ID: " + customerId);
        }
    }

    private static void addItemsToBill(BillService billService,
                                       HashMap<Integer, Bill> billMap,
                                       int customerId,
                                       Scanner scanner) {
        Bill bill = billMap.get(customerId);
        if (bill == null) {
            System.out.println("No existing bill found for Customer ID: " + customerId);
            return;
        }

        billService.viewItemCategories();
        ArrayList<Item> availableItems = billService.createItems();
        for (int i = 0; i < availableItems.size(); i++) {
            Item item = availableItems.get(i);
            System.out.printf("%d. %s | Price tag: Rs %.2f%n",
                    i + 1, item.getName(), item.getPrice());
        }

        System.out.print("Select an item number (0 to cancel): ");
        int itemChoice = scanner.nextInt();
        if (itemChoice > 0 && itemChoice <= availableItems.size()) {
            bill.addItem(availableItems.get(itemChoice - 1));
            System.out.println("Item added to the bill.");
        } else if (itemChoice != 0) {
            System.out.println("Invalid item selection.");
        }
    }
}
