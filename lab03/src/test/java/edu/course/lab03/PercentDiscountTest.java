package edu.course.lab03;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PercentDiscountTest {

    @Test
    void twentyPercentOfHundredIsEighty() {
        DiscountPolicy policy = new PercentDiscount(20);
        double result = policy.apply(100.0);
        assertEquals(80.0, result, 0.0001);
    }

    @Test
    void throwsForPercentOutOfRange() {
        assertThrows(IllegalArgumentException.class, () -> new PercentDiscount(-1));
        assertThrows(IllegalArgumentException.class, () -> new PercentDiscount(101));
    }

    @Test
    void throwsForNegativePrice() {
        DiscountPolicy policy = new PercentDiscount(10);

        assertThrows(IllegalArgumentException.class, () -> policy.apply(-50.0));
    }
}