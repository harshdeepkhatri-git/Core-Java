package com.ExceptionHandling;

import java.util.Scanner;

public class Task01 {
    public static void main (String [] args){
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Enter a number:  ");
            String n = sc.nextLine();
            int m  = Integer.parseInt(n);
            System.out.println(m);

        }
        catch (NumberFormatException e){
            System.out.println("Please enter a valid integer");
        }
    }
}
