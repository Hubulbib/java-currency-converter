package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Выберите валюту: 1 - USD, 2 - EUR: ");
        Currency curr = Currency.USD;
        int currency = scanner.nextInt();
        while (currency < 1 || currency > 2) {
            currency = scanner.nextInt();
        }
        if (currency == 1) curr = Currency.USD;
        else curr = Currency.EUR;

        System.out.print("Введите сумму в рублях: ");
        int value = scanner.nextInt();

        Converter converter = new Converter();
        System.out.printf("%f ", converter.convert(curr, value));
        if (curr == Currency.USD) System.out.println("USD");
        else System.out.println("EUR");
    }
}