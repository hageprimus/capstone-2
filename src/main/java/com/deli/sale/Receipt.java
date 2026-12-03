package com.deli.sale;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.format.DateTimeFormatter;

public abstract class Receipt {
    private Receipt(){}

    public static void writeOrder(Order toWrite) throws IOException {
        DateTimeFormatter fileName = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        String orderTime = toWrite.getTime().format(fileName);
        BufferedWriter fileWriter = new BufferedWriter(new FileWriter("src/main/resources/" + orderTime + ".txt"));
        fileWriter.write(toWrite.toReceipt());
        fileWriter.close();
    }
}