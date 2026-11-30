package com.ExceptionHandling;

import java.util.Scanner;

public class Task04 {

   public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Please enter the first number: ");
           int numerator = Integer.parseInt(sc.nextLine());

           System.out.println("Please enter the second number: ");
           int denominator = Integer.parseInt(sc.nextLine());

           double result = divide(numerator, denominator);
           System.out.println("The result is: " + result);
        }
        catch (NumberFormatException e) {
            System.out.println("please enter valid integer.");
        }
        catch (ArithmeticException e) {
            System.out.println("division by zero is not possible");
        }
        finally {
            sc.close();
        }

    }

    static double divide(int numerator, int denominator){
        if (denominator == 0){
            throw new ArithmeticException("Denominatore cannot be zero.");
        }
        return (double) numerator / denominator;
    }
}
