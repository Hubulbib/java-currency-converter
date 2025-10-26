package org.example;

enum Currency {
    USD,
    EUR
}

public class Converter {
    final public double USD_RATE = 90.0;
    final public double EUR_RATE = 100.0;

    double convert(Currency currency, int value) {
        if (currency == Currency.USD) {
            return value / USD_RATE;
        }
        return value / EUR_RATE;
    }
}
