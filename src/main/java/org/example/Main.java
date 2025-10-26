package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите сумму в рублях: ");
        int value = scanner.nextInt();

        Converter converter = new Converter();
        System.out.printf("%f $", converter.convert(value));
    }
}