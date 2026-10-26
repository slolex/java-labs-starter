package edu.course.lab03;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class NoDiscountTest {

    @Test
    void returnsSamePrice() {
        DiscountPolicy policy = new NoDiscount();
        double result = policy.apply(100.0);
        assertEquals(100.0, result, 0.0001);
    }

    @Test
    void throwsForNegativePrice() {
        DiscountPolicy policy = new NoDiscount();
        assertThrows(IllegalArgumentException.class, () -> policy.apply(-1.0));
    }
}