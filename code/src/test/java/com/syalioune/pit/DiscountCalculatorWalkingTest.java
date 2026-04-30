package com.syalioune.pit;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Eight generations of walking tests.
 *
 * Each {@code @Nested} class is greener than the last, but verifies almost
 * nothing. By Generation 8 we hit 100% line/branch coverage with a mutation
 * score still around 45%. Showcased in Act 2 of the talk.
 */
@DisplayName("The Walking Tests — eight generations of brain-dead-but-green")
class DiscountCalculatorWalkingTest {

    private final DiscountCalculator calc = new DiscountCalculator();

    @Nested
    @DisplayName("Gen 1 — The Empty Husk")
    class Gen1_TheEmptyHusk {
        @Test
        void itRuns() {
            calc.discountedPrice(10_000, 2, null);
        }
    }

    @Nested
    @DisplayName("Gen 2 — assertNotNull")
    class Gen2_AssertNotNull {
        @Test
        void resultIsNotNull() {
            Integer result = calc.discountedPrice(10_000, 2, null);
            assertNotNull(result);
        }
    }

    @Nested
    @DisplayName("Gen 3 — The Mirror")
    class Gen3_TheMirror {
        @Test
        void computeIsConsistentWithItself() {
            assertEquals(
                calc.discountedPrice(10_000, 2, null),
                calc.discountedPrice(10_000, 2, null)
            );
        }
    }

    @Nested
    @DisplayName("Gen 4 — The Happy Path")
    class Gen4_TheHappyPath {
        @Test
        void aSingleHardCodedCase() {
            assertEquals(9_000, calc.discountedPrice(10_000, 0, null));
        }
    }

    @Nested
    @DisplayName("Gen 5 — assertTrue with a loose predicate")
    class Gen5_LoosePredicate {
        @Test
        void resultIsNonNegative() {
            int result = calc.discountedPrice(10_000, 2, null);
            assertTrue(result >= 0);
        }
    }

    @Nested
    @DisplayName("Gen 6 — The Try-Catch Swallow")
    class Gen6_TryCatchSwallow {
        @Test
        void doesNotCrashEvenOnNegativePrice() {
            try {
                calc.discountedPrice(-1, 0, null);
            } catch (Exception ignored) {
                // shhh
            }
        }
    }

    @Nested
    @DisplayName("Gen 7 — AssertJ Theatre")
    class Gen7_AssertJTheatre {
        @Test
        void looksProfessional() {
            Integer result = calc.discountedPrice(10_000, 2, null);
            Assertions.assertThat(result)
                .isNotNull()
                .isInstanceOf(Integer.class)
                .isNotNegative();
        }
    }

    @Nested
    @DisplayName("Gen 8 — One per branch, never the boundary")
    class Gen8_OnePerBranchNeverTheBoundary {

        @Test
        void belowFiftyDollars() {
            calc.discountedPrice(1_000, 0, null);
        }

        @Test
        void belowHundredDollars() {
            calc.discountedPrice(7_500, 0, null);
        }

        @Test
        void belowFiveHundredDollars() {
            calc.discountedPrice(20_000, 0, null);
        }

        @Test
        void aboveFiveHundredDollars() {
            calc.discountedPrice(60_000, 0, null);
        }

        @Test
        void withPromoCode() {
            calc.discountedPrice(10_000, 0, "BLACKFRIDAY");
        }

        @Test
        void withLoyalty() {
            calc.discountedPrice(10_000, 3, null);
        }

        @Test
        void rejectsNegativePrice() {
            assertThrows(IllegalArgumentException.class,
                () -> calc.discountedPrice(-1, 0, null));
        }
    }
}
