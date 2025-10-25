package discount;

public class StudentDiscountStrategy implements DiscountStrategy {
    private static final float DISCOUNT_PERCENTAGE = 0.05f;
    private static final float BASE_MULTIPLIER = 1f;
    private static final String SUCCESSFUL_MSG = "Valid student ID. 5% discount applied.";
    private static final String FAILED_MSG = "Invalid student id. No discount applied";
    private final String studentId;

    public StudentDiscountStrategy(String studentId) {
        this.studentId = studentId;
    }

    @Override
    public float applyDiscount(float totalPrice) {
        if (isValidStudentId(studentId)) {
            System.out.println(SUCCESSFUL_MSG);
            return totalPrice * (BASE_MULTIPLIER - DISCOUNT_PERCENTAGE);
        } else {
            System.out.println(FAILED_MSG);
            return totalPrice;
        }
    }



    private boolean isValidStudentId(String id) {
        return id.length() >= 6; //suppose
    }
}
