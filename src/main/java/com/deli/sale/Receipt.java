package com.deli.sale;

import com.deli.data.DeliData;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.format.DateTimeFormatter;

public abstract class Receipt {
    private Receipt(){}

    /**
     * Writes an {@link Order} to an external .txt file containing a formatted log of all the {@link com.deli.food.Item}s within and their prices.
     * The file name will always be the date and time that the order was created, in the yyyyMMdd-HHmmss format.
     * The output path can be modified by changing the OUTPUT_PATH constant in {@link DeliData}.
     * @param toWrite The {@link Order} to parse and write to an external file.
     */
    public static void writeOrder(Order toWrite) throws IOException {
        DateTimeFormatter fileName = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        String orderTime = toWrite.getTime().format(fileName);
        BufferedWriter fileWriter = new BufferedWriter(new FileWriter(DeliData.OUTPUT_PATH + orderTime + ".txt"));
        fileWriter.write(toWrite.toReceipt());
        fileWriter.close();
    }
}