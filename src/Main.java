import discount.*;
import java.util.Scanner;

public class Main {
    private static final String CURRENCY = "KZT";
    private static final float INITIAL_TOTAL = 1000f; //suppose
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Current total: " + INITIAL_TOTAL + CURRENCY);
        System.out.print("Choose discount type (1 - Promo code, 2 - Student, 3 - None): ");
        String discountType = sc.nextLine();

        DiscountStrategy strategy;

        switch (discountType) {
            case "1":
                System.out.print("Enter promo code: ");
                String code = sc.nextLine();
                strategy = new PromoCodeDiscountStrategy(code);
                break;
            case "2":
                System.out.print("Enter student ID: ");
                String id = sc.nextLine();
                strategy = new StudentDiscountStrategy(id);
                break;
            default:
                strategy = new NoDiscountStrategy();
                break;
        }
        float finalPrice = strategy.applyDiscount(INITIAL_TOTAL);
        System.out.println("Final total: " + finalPrice + " " + CURRENCY);
        sc.close();
    }
}