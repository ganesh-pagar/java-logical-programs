package com.nit.arrays_logicals;


import java.util.Scanner;

public class NeonNumber {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int num = sc.nextInt();

        int square = num * num;
        int sum = 0;

        while (square > 0) {
            int rem = square % 10;
            sum = sum + rem;
            square = square / 10;
        }

        if (sum == num) {
            System.out.println(num + " is a Neon Number");
        } else {
            System.out.println(num + " is not a Neon Number");
        }

        sc.close();
    }
}

