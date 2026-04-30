package com.syalioune.pit;

/**
 * Computes the final price of an item after applying a combination of
 * discount rules: a price-tier discount, a loyalty discount based on the
 * customer's number of loyalty years, and an optional promotional code.
 *
 * <p>The total discount percentage is the sum of three components:
 * <ul>
 *   <li><b>Tier discount</b> — derived from the item price:
 *     <ul>
 *       <li>price &lt; 5000 cents: 0%</li>
 *       <li>5000 &le; price &lt; 10000 cents: 5%</li>
 *       <li>10000 &le; price &lt; 50000 cents: 10%</li>
 *       <li>price &ge; 50000 cents: 15%</li>
 *     </ul>
 *   </li>
 *   <li><b>Loyalty discount</b> — equal to the number of loyalty years,
 *       clamped to the inclusive range [0, 5], expressed as a percentage.</li>
 *   <li><b>Promotional discount</b> — 20% if the promo code is exactly
 *       {@code "BLACKFRIDAY"}, otherwise 0%.</li>
 * </ul>
 *
 * <p>All monetary values are expressed in cents to avoid floating-point
 * rounding issues. Discount calculations use integer arithmetic, so the
 * resulting discount is truncated toward zero.
 *
 * <p>This class is stateless and thread-safe.
 */
public class DiscountCalculator {

    /**
     * Returns the final price after applying tier, loyalty, and promotional
     * discounts to the supplied base price.
     *
     * <p>The discount is computed as
     * {@code priceCents * (tierPercent + loyaltyPercent + promoPercent) / 100}
     * using integer arithmetic, and is then subtracted from {@code priceCents}.
     * Because the total discount percentage can exceed 100% (for example, a
     * high-tier price combined with 5 loyalty years and the {@code BLACKFRIDAY}
     * promo), callers should be aware that the returned value may be negative.
     *
     * @param priceCents   the base price in cents; must be non-negative
     * @param loyaltyYears the customer's loyalty tenure in whole years; values
     *                     below 0 are treated as 0 and values above 5 are
     *                     treated as 5
     * @param promoCode    an optional promotional code; only the exact value
     *                     {@code "BLACKFRIDAY"} grants an additional 20%
     *                     discount. May be {@code null}
     * @return the discounted price in cents
     * @throws IllegalArgumentException if {@code priceCents} is negative
     */
    public Integer discountedPrice(int priceCents, int loyaltyYears, String promoCode) {
        if (priceCents < 0) {
            throw new IllegalArgumentException("price must be non-negative");
        }
        int tierPercent = tierPercentFor(priceCents);
        int loyaltyPercent = clamp(loyaltyYears, 0, 5);
        int promoPercent = "BLACKFRIDAY".equals(promoCode) ? 20 : 0;
        int totalPercent = tierPercent + loyaltyPercent + promoPercent;
        int discount = priceCents * totalPercent / 100;
        return priceCents - discount;
    }

    /**
     * Resolves the tier-based discount percentage for the given price.
     *
     * <p>The tiers are defined as:
     * <ul>
     *   <li>{@code priceCents < 5000}: 0%</li>
     *   <li>{@code 5000 <= priceCents < 10000}: 5%</li>
     *   <li>{@code 10000 <= priceCents < 50000}: 10%</li>
     *   <li>{@code priceCents >= 50000}: 15%</li>
     * </ul>
     *
     * @param priceCents the price in cents used to select the tier
     * @return the tier discount percentage (0, 5, 10, or 15)
     */
    private int tierPercentFor(int priceCents) {
        if (priceCents < 5_000)  return 0;
        if (priceCents < 10_000) return 5;
        if (priceCents < 50_000) return 10;
        return 15;
    }

    /**
     * Clamps {@code value} into the inclusive range {@code [min, max]}.
     *
     * @param value the value to clamp
     * @param min   the inclusive lower bound
     * @param max   the inclusive upper bound
     * @return {@code min} if {@code value < min}, {@code max} if
     *         {@code value > max}, otherwise {@code value}
     */
    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }
}
