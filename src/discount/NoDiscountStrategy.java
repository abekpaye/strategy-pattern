package discount;

public class NoDiscountStrategy implements DiscountStrategy {
    @Override
    public float applyDiscount(float totalPrice) {
        return totalPrice;
    }
}