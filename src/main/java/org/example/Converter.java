package org.example;

public class Converter {
    final public double USD_RATE = 90.0;

    double convert(int value) {
        return value / USD_RATE;
    }
}
