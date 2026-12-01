package com.ExceptionHandling;

import java.util.Scanner;

public class Task06 {
    public static void main (String [] args){
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Enter a number: ");
            int number = Integer.parseInt(sc.nextLine());
            System.out.println("Number entered: " + number);
        } catch (NumberFormatException e) {
            System.out.println(" Invalid number ");
            System.out.println(e.getMessage());
        }
        finally {
            System.out.println("Input check finished");
        }
    }
}
