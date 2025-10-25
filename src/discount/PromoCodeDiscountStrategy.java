package discount;

public class PromoCodeDiscountStrategy implements DiscountStrategy {
    private static final float DISCOUNT_PERCENTAGE = 0.08f;
    private static final float BASE_MULTIPLIER = 1f;
    private static final String PROMO_CODE = "HELLO";
    private static final String SUCCESSFUL_MSG = "Valid promo code. 8% discount applied.";
    private static final String FAILED_MSG = "Invalid promo code. No discount applied";
    private final String enteredPromoCode;

    public PromoCodeDiscountStrategy(String enteredPromoCode) {
        this.enteredPromoCode = enteredPromoCode;
    }

    @Override
    public float applyDiscount(float totalPrice) {
        if (PROMO_CODE.equalsIgnoreCase(enteredPromoCode)) {
            System.out.println(SUCCESSFUL_MSG);
            return totalPrice * (BASE_MULTIPLIER - DISCOUNT_PERCENTAGE);
        }
        System.out.println(FAILED_MSG);
        return totalPrice;
    }
}
