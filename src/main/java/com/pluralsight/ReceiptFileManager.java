package com.pluralsight;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptFileManager {
    private String folderPath;

    public ReceiptFileManager() {
        this.folderPath = "receipts";
    }

    public void saveReceipt(Order order) {

        File folder = new File(folderPath);
        if (!folder.exists()) {
            folder.mkdirs();
        }


        String fileName = generateFileName(order.getOrderDate());
        String filePath = folderPath + "/" + fileName;


        try {
            FileWriter writer = new FileWriter(filePath);
            writer.write(order.getOrderDetails());
            writer.close();
            System.out.println("Receipt saved: " + filePath);
        } catch (IOException e) {
            System.out.println("Could not save the receipt: " + e.getMessage());
        }
    }


    private String generateFileName(LocalDateTime date) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        return date.format(formatter) + ".txt";
    }
}
