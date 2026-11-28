package com.ExceptionHandling;

import java.util.Scanner;

public class Task03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Integer number = null;
        Integer number2 = null;

        try {
            System.out.print("Enter first number: ");
            try {
                number = Integer.parseInt(sc.nextLine());
            }
            catch (NumberFormatException e) {
                System.out.println("First input must be a valid integer.");
            }

            System.out.print("Enter second number: ");
            try {
                number2 = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Second input must be a valid integer.");
            }

            if (number != null && number2 != null) {
                if (number2 == 0) {
                    System.out.println("Division by zero is not possible.");
                } else {
                    double result = (double) number / number2;
                    System.out.println("The result is: " + result);
                }
            } else {
                System.out.println("Division skipped because an input was invalid.");
            }
        } finally {
            System.out.println("Program finished.");
            sc.close();
        }
    }
}