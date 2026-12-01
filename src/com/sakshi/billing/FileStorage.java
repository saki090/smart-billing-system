package com.sakshi.billing;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;

public class FileStorage {
    private final String fileName;

    public FileStorage() {
        this("bills.dat");
    }

    public FileStorage(String fileName) {
        this.fileName = fileName;
    }

    public void saveBillsToFile(HashMap<Integer, Bill> billMap) {
        try (ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream(fileName))) {
            output.writeObject(billMap);
        } catch (IOException exception) {
            System.out.println("Unable to save bills: " + exception.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public HashMap<Integer, Bill> loadBillsFromFile() {
        try (ObjectInputStream input = new ObjectInputStream(
                new FileInputStream(fileName))) {
            Object data = input.readObject();
            if (data instanceof HashMap) {
                return (HashMap<Integer, Bill>) data;
            }
        } catch (IOException | ClassNotFoundException exception) {
            System.out.println("Unable to load bills: " + exception.getMessage());
        }
        return new HashMap<>();
    }
}
