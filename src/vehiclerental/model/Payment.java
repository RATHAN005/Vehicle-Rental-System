package vehiclerental.model;

import java.time.LocalDate;
import vehiclerental.model.enums.PaymentMethod;
import vehiclerental.model.enums.PaymentStatus;

public class Payment {
    private int paymentId;
    private double amount;
    private LocalDate paymentDate;
    private PaymentMethod method;
    private PaymentStatus status;

    public Payment(int paymentId, double amount, PaymentMethod method) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.paymentDate = LocalDate.now();
        this.method = method;
        this.status = PaymentStatus.PENDING;
    }

    public void processPayment() {
        this.status = PaymentStatus.COMPLETED;
        System.out.println("Processing " + method + " payment of " + amount + "...");
        System.out.println("Payment Successful!");
    }

    public void refundPayment() {
        System.out.println("Refunding payment of " + amount + "...");
    }

    public int getPaymentId() {
        return paymentId;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public PaymentMethod getMethod() {
        return method;
    }

    public PaymentStatus getStatus() {
        return status;
    }
}
