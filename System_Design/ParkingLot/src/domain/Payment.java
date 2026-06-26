package domain;

import java.util.UUID;

public class Payment {
    private final UUID id;
    private final UUID ticketID;
    private final double paymentAmount;
    private final PaymentGateway paymentGateway;
    private final  PaymentStatus paymentStatus;

    public enum PaymentGateway{
        BHIM,CASH,PHONEPAY
    }

    public enum PaymentStatus{
        FAILED, PENDING, SUCCESS
    }

    public Payment(UUID ticketID, double paymentAmount, PaymentGateway paymentGateway){
        this.id = UUID.randomUUID();
        this.ticketID = ticketID;
        this.paymentAmount = paymentAmount;
        this.paymentGateway = paymentGateway;
        this.paymentStatus = PaymentStatus.PENDING;
    }

    @Override
    public String toString() {
        return "Payment Method{" +
                " \n id=" + id +
                ", \n  PaymentAmount='" + paymentAmount +
                ", \n  PaymentGateway=" + paymentGateway +
                ", \n  PaymentStatus=" + paymentStatus +
                '}';
    }
}
