package com.ExceptionHandling;

import java.util.Scanner;

public class Task02 {
    public static void main (String [] args){
           Scanner sc = new Scanner(System.in);

           try {
               System.out.println("Enter first number : ");
               String a = sc.nextLine();
               int number = Integer.parseInt(a);

               System.out.println("Enter second number : ");
               String b = sc.nextLine();
               int number2 = Integer.parseInt(b);

               if (number2 == 0){
                   throw new ArithmeticException("Division by zero");
               }
               double result = (double) number / number2;
               System.out.println("The result is : "+ result);


           }
           catch (NumberFormatException e){
               System.out.println("Invalid input");
           }
           catch (ArithmeticException e){
               System.out.println("Invalid input division by zero is not possible." );
           }

           finally {
               System.out.println("Program Finished");
               sc.close();
           }
    }
}
