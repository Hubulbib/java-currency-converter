package org.example;

public class Main {
    public static void main(String[] args) {
        Converter converter = new Converter();
        System.out.printf("%f $", converter.convert(1000));
    }
}