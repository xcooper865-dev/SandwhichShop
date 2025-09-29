package com.pluralsight;


import java.util.Scanner;

public class SandwichShop {
    public static void main(String[] args) {

        System.out.printf("Hello and welcome!");


        float optionSmall = 5.45f;
        float optionLarge = 8.89f;

        // price of the burger options

        Scanner Scanner = new Scanner(System.in);

        System.out.print(" price of " + optionSmall);

        optionSmall = Scanner.nextFloat();

        System.out.print(" price of " + optionLarge);

        optionLarge = Scanner.nextFloat();

    }
}