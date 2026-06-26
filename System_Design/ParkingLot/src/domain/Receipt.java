package domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class Receipt {
    private UUID receiptID;
    private final UUID ticketID;
    private final double parkingFare;
    private final LocalDateTime exitTime;
    private final PaymentStatus paymentStatus;

    private enum PaymentStatus{
        FAILED, PENDING, SUCCESS
    }


    public Receipt(UUID ticketID, double parkingFare) {
        this.receiptID = UUID.randomUUID();
        this.ticketID = ticketID;
        this.parkingFare = parkingFare;
        this.exitTime = LocalDateTime.now();
        this.paymentStatus = PaymentStatus.PENDING;
    }

    @Override
    public String toString() {
        return "Receipt{" +
                " \n id=" + receiptID +
                ", \n  ticketId=" + ticketID +
                ", \n exitTime=" + exitTime +
                ", \n  totalFee=" + parkingFare +
                ", \n paymentStatus=" + paymentStatus +
                '}';
    }
}
