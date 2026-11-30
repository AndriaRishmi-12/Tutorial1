package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DigitalProductTest {
    @Test
    void shouldUpdatePriceWhenValid() {
        DigitalProduct ebook = new DigitalProduct(1L, "E-book", 9.99, 22.2, "/dl/1");

        ebook.setPrice(7.49);

        assertEquals(7.49, ebook.getPrice(), 0.001);
    }

    @Test
    void shouldRejectNegativePrice() {
        DigitalProduct ebook = new DigitalProduct(1L, "E-book", 9.99, 5.2, "/dl/1");

        assertThrows(IllegalArgumentException.class, () -> ebook.setPrice(-0.01));
    }

    @Test
    void shouldApplyDiscountWhenRateInRange() {
        DigitalProduct ebook = new DigitalProduct(1L, "E-book", 9.99, 22.2, "/dl/1");

        ebook.applyDiscount(0.10);

        assertEquals(8.991, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldApplyDiscountAtLowerBoundaryZero() {
        DigitalProduct ebook = new DigitalProduct(1L, "E-book", 9.99, 22.2, "/dl/1");

        ebook.applyDiscount(0.0);

        assertEquals(9.99, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldApplyDiscountAtUpperBoundaryTwentyPercent() {
        DigitalProduct ebook = new DigitalProduct(1L, "E-book", 9.99, 22.2, "/dl/1");

        ebook.applyDiscount(0.20);

        assertEquals(7.992, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldRejectDiscountBelowZero() {
        DigitalProduct ebook = new DigitalProduct(1L, "E-book", 9.99, 22.2, "/dl/1");

        assertThrows(IllegalArgumentException.class, () -> ebook.applyDiscount(-0.01));
    }

    @Test
    void shouldRejectDiscountAboveTwentyPercent() {
        DigitalProduct ebook = new DigitalProduct(1L, "E-book", 9.99, 22.2, "/dl/1");

        assertThrows(IllegalArgumentException.class, () -> ebook.applyDiscount(0.21));
    }

    @Test
    void shouldKeepDiscountedPriceUnchangedAfterRejectedDiscount() {
        DigitalProduct ebook = new DigitalProduct(1L, "E-book", 9.99, 22.2, "/dl/1");

        assertThrows(IllegalArgumentException.class, () -> ebook.applyDiscount(0.21));
        assertEquals(9.99, ebook.getDiscountedPrice(), 0.001);
    }
}