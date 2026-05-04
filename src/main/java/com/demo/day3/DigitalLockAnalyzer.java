package com.demo.day3;

import java.util.Scanner;

public class DigitalLockAnalyzer {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter security code: ");
        int code = sc.nextInt();

        
        if (code <= 0) {
            System.out.println("error the code should only in positive");
            return;
        }

        int originalCode = code;
        boolean hiddenTrigger = false;

        StringBuilder transformedSequence = new StringBuilder();
        int transformedSum = 0;

        while (code > 0) {
            int digit = code % 10;

            if (digit == 5) {
                hiddenTrigger = true; 
            }

            int Value;

            if (digit % 2 == 0) {
                Value = digit * digit;           
            } else {
                Value = digit * digit * digit;   
            }

            transformedSum +=Value;
            transformedSequence.insert(0, Value + ", ");

            code = code / 10;
        }

     
        transformedSequence.setLength(transformedSequence.length() - 2);

        
        int finalValue;
        if (transformedSum % 2 == 0) {
            finalValue = transformedSum / 2;
        } else {
            finalValue = transformedSum * 3 + 1;
        }

       
        String securityLevel;
        if (finalValue <= 50) {
            securityLevel = "Weak";
        } else if (finalValue <= 150) {
            securityLevel = "Moderate";
        } else if (finalValue <= 300) {
            securityLevel = "Strong";
        } else {
            securityLevel = "Ultra Secure";
        }

        
        System.out.println("\nOriginal Code: " + originalCode);
        System.out.println("Transformed Sequence: " + transformedSequence);
        System.out.println("Transformed Sum: " + transformedSum + " → Final Value: " + finalValue);
        System.out.println("Security Level: " + securityLevel);

      
        if (hiddenTrigger) {
            System.out.println("Hidden Security Trigger Activated!");
        }

        sc.close();
    }
}