package edu.course.lab03;

public class PercentDiscount implements DiscountPolicy {
    private final double percent;
    public PercentDiscount(double percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Процент должен быть от 0 до 100");
        }
        this.percent = percent;
    }
    @Override
    public double apply(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("цена не может быть отрицательной");
        }
        double discount = price * percent / 100;
        return price - discount;
    }
}
