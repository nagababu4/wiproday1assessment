package com.demo.day1;

import java.util.Scanner;

public class LoginValidation {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter username:");
        String user = sc.nextLine();

        System.out.println("Enter password:");
        int password = sc.nextInt();

        if (user.equals("admin") && password == 1234) {
            System.out.println("Login successful");
        } else {
            System.out.println("Invalid credentials");
        }
    }
}