package com.example.lab5;

public class CurrencyRate {

    String code;
    double rate;

    public CurrencyRate(String c, double r) {
        code = c;
        rate = r;
    }

    public String getCode() {
        return code;
    }

    public double getRate() {
        return rate;
    }
}
