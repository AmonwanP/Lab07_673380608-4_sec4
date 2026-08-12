package com.example.Lab7_673380608_4_Sec4.strategy;
public class DiscountContext {
    private DiscountStrategy strategy;
    public void setStrategy(DiscountStrategy strategy) { this.strategy = strategy; }
    public double executeStrategy(double price) {
        if (strategy == null) return price;
        return strategy.calculateDiscount(price);
    }
}
