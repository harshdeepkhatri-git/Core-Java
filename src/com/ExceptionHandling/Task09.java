package com.ExceptionHandling;

import java.util.Scanner;

public class Task09 {
    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter you age: ");
        int age = sc.nextInt();

          try {
              checkAge(age);
          }
          catch (InvalidAgeException e){
              System.out.println(e.getClass().getSimpleName());
              System.out.println("Invalid age");
          }

    }
    static void checkAge(int age) throws InvalidAgeException {
        if (age < 18){
            throw new InvalidAgeException();
        }
        else {
            System.out.println("Valid age: "+ age);
        }
    }
}

class InvalidAgeException extends Exception {

}
