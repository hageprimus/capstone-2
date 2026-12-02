package com.deli.sale;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public abstract class Receipt {
    private Receipt(){}

    public static void writeOrder(Order toWrite) throws IOException {
        String orderTime = toWrite.getTime().toString();
        BufferedWriter fileWriter = new BufferedWriter(new FileWriter("src/main/resources/" + orderTime));
        fileWriter.write(toWrite.toReceipt());
        fileWriter.close();
    }
}