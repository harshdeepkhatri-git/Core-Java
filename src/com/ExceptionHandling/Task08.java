package com.ExceptionHandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Task08 {
    public static void main(String [] args) {
        try {
//            readFile();
          String firstLine =  readFirstLine("sample.txt");
            System.out.println(firstLine);
        }
        catch (IOException e) {
            System.out.println("File read failed: "+ e.getMessage());

        }

    }

//      static void readFile() throws IOException {
//        throw new IOException();
//    }

    static String readFirstLine(String filePath)throws IOException{
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))){
            return br.readLine();

        }
    }
}
