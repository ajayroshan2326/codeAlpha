import java.util.UUID;

public class PaymentService {

    public Payment processPayment(double amount) {
        String transactionId = UUID.randomUUID().toString();
        System.out.println("\nPayment Successful!");
        return new Payment(transactionId, amount);
    }
}
