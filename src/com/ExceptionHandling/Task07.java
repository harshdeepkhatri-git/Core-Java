package com.ExceptionHandling;

import java.util.Scanner;

public class Task07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Enter first number: ");
            int num = Integer.parseInt(sc.nextLine());

            System.out.println("Enter Second number: ");
            int num2 = Integer.parseInt(sc.nextLine());

            int result = num / num2;
            System.out.println("The result is : " + result);

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid integers !! ");
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }
        catch (Exception e){
            System.out.println("Something went wrong !! ");
        }
        finally {
            System.out.println("Finished");
            sc.close();
        }
        System.out.println("Program ended");
    }
}

