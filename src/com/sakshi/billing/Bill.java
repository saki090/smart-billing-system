package com.sakshi.billing;

import java.io.Serializable;
import java.util.ArrayList;

public class Bill implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int billId;
    private final int customerId;
    private final ArrayList<Item> items = new ArrayList<>();

    public Bill(int billId, int customerId) {
        this.billId = billId;
        this.customerId = customerId;
    }

    public int getBillId() {
        return billId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public ArrayList<Item> getItems() {
        return new ArrayList<>(items);
    }

    public void addItem(Item item) {
        if (item != null) {
            items.add(item);
        }
    }

    public void removeItem(Item item) {
        items.remove(item);
    }
}
