package com.example;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.nio.charset.Charset;

public class Store {
    public void writeNumbers(String line) {
        try {
            tryWriteNumbers(line);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private static void tryWriteNumbers(String line) throws Exception {
        FileWriter fileWriter = new FileWriter(
            "szamok.txt",
            Charset.forName("utf-8"),
            true
        );
        PrintWriter printWriter = new PrintWriter(fileWriter);
        printWriter.println(line);
        printWriter.close();
        fileWriter.close();
    }
}
