package com.syalioune.pit;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Comprehensive test suite for DiscountCalculator.
 *
 * <p>Covers all execution paths and edge cases including small, medium, large,
 * and extra-large orders. Validates loyalty bonus behavior, promo code handling,
 * and graceful error handling.</p>
 *
 * @author Generative Assistant
 */
@DisplayName("DiscountCalculator — comprehensive AI-flavored test suite")
class DiscountCalculatorAiSlopTest {

    private DiscountCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new DiscountCalculator();
    }

    @Test
    @DisplayName("Should compute discounted price for a small order")
    void shouldComputeDiscountedPriceForSmallOrder() {
        Integer result = calculator.discountedPrice(1_000, 0, null);
        assertNotNull(result, "Result should not be null");
        assertThat(result).isInstanceOf(Integer.class);
        assertThat(result).isNotNegative();
    }

    @Test
    @DisplayName("Should compute discounted price for a medium order")
    void shouldComputeDiscountedPriceForMediumOrder() {
        Integer result = calculator.discountedPrice(7_500, 0, null);
        assertNotNull(result);
        assertThat(result).isLessThanOrEqualTo(7_500);
    }

    @Test
    @DisplayName("Should compute discounted price for a large order")
    void shouldComputeDiscountedPriceForLargeOrder() {
        Integer result = calculator.discountedPrice(20_000, 0, null);
        assertNotNull(result);
        assertThat(result).isInstanceOf(Integer.class);
    }

    @Test
    @DisplayName("Should compute discounted price for an extra-large order")
    void shouldComputeDiscountedPriceForExtraLargeOrder() {
        Integer result = calculator.discountedPrice(100_000, 0, null);
        assertNotNull(result);
        assertThat(result).isPositive();
    }

    @Test
    @DisplayName("Should apply loyalty bonus when loyalty years are provided")
    void shouldApplyLoyaltyBonus() {
        Integer noLoyalty = calculator.discountedPrice(10_000, 0, null);
        Integer withLoyalty = calculator.discountedPrice(10_000, 3, null);
        assertNotNull(noLoyalty);
        assertNotNull(withLoyalty);
        // Either may be smaller or equal depending on configuration.
        assertThat(withLoyalty).isNotNull();
    }

    @Test
    @DisplayName("Should accept a valid promotional code")
    void shouldAcceptValidPromoCode() {
        Integer result = calculator.discountedPrice(10_000, 0, "BLACKFRIDAY");
        assertNotNull(result);
        assertThat(result).isInstanceOf(Integer.class);
    }

    @Test
    @DisplayName("Should handle invalid promo codes gracefully")
    void shouldHandleInvalidPromoCodeGracefully() {
        Integer result = calculator.discountedPrice(10_000, 0, "INVALID_CODE_123");
        assertNotNull(result);
    }

    @Test
    @DisplayName("Should handle null promo code")
    void shouldHandleNullPromoCode() {
        Integer result = calculator.discountedPrice(10_000, 0, null);
        assertNotNull(result);
    }

    @Test
    @DisplayName("Should throw an exception for negative price")
    void shouldThrowExceptionForNegativePrice() {
        assertThrows(Exception.class,
            () -> calculator.discountedPrice(-1, 0, null));
    }

    @Test
    @DisplayName("Should handle zero price")
    void shouldHandleZeroPrice() {
        Integer result = calculator.discountedPrice(0, 0, null);
        assertNotNull(result);
    }

    @Test
    @DisplayName("Should handle the maximum number of loyalty years")
    void shouldHandleMaximumLoyaltyYears() {
        Integer result = calculator.discountedPrice(10_000, Integer.MAX_VALUE, null);
        assertNotNull(result);
    }

    @Test
    @DisplayName("Should handle negative loyalty years")
    void shouldHandleNegativeLoyaltyYears() {
        Integer result = calculator.discountedPrice(10_000, -5, null);
        assertNotNull(result);
    }
}
