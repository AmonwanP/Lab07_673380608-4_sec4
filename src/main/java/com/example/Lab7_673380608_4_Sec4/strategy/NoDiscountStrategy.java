package com.example.Lab7_673380608_4_Sec4.strategy;
public class NoDiscountStrategy implements DiscountStrategy {
    @Override
    public double calculateDiscount(double price) { return price; }
}