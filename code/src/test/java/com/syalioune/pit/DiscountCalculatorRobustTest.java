package com.syalioune.pit;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * The "after" picture used in Act 4. Parameterized boundary tests that
 * actually kill the mutants the walking tests let through.
 */
@DisplayName("DiscountCalculator — robust suite that kills mutants")
class DiscountCalculatorRobustTest {

    private final DiscountCalculator calc = new DiscountCalculator();

    @ParameterizedTest(name = "[{index}] price={0}c loyalty={1} promo={2} → {3}c")
    @CsvSource(nullValues = "null", value = {
        // priceCents, loyaltyYears, promoCode,    expected
        "        1,             0, null,                1",  // tiny → no discount
        "     4999,             0, null,             4999",  // just below 50$ tier
        "     5000,             0, null,             4750",  // boundary into 5%
        "     9999,             0, null,             9500",  // just below 100$ tier
        "    10000,             0, null,             9000",  // boundary into 10%
        "    49999,             0, null,            45000",  // just below 500$ tier
        "    50000,             0, null,            42500",  // boundary into 15%
        "    10000,             1, null,             8900",  // 10% + 1% loyalty
        "    10000,             5, null,             8500",  // capped loyalty
        "    10000,            99, null,             8500",  // loyalty cap holds
        "    10000,             0, BLACKFRIDAY,      7000",  // promo +20%
        "    10000,             0, expired,          9000",  // wrong promo ignored
        "        0,             0, null,                0",  // zero edge
    })
    void discountedPriceMatchesTable(int price, int loyalty, String promo, int expected) {
        assertEquals(expected, calc.discountedPrice(price, loyalty, promo));
    }

    @Test
    void rejectsNegativePriceWithMessage() {
        IllegalArgumentException ex = assertThrows(
            IllegalArgumentException.class,
            () -> calc.discountedPrice(-1, 0, null)
        );
        assertTrue(ex.getMessage().contains("non-negative"),
            "message should mention 'non-negative', was: " + ex.getMessage());
    }
}
