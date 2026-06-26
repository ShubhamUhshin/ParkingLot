package domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class Ticket {
    private final UUID ticketID;
    private final LocalDateTime entryTime;
    private final UUID vehicleID;
    private final UUID slotID;
    private final boolean isActive;

    public Ticket(UUID vehicleID, UUID slotID) {
        this.ticketID = UUID.randomUUID();
        this.entryTime = LocalDateTime.now();
        this.vehicleID = vehicleID;
        this.slotID = slotID;
        this.isActive = true;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                " \n id=" + ticketID +
                ", \n  vehicleId=" + vehicleID +
                ", \n  slotId=" + slotID +
                ", \n entryTime=" + entryTime +
                ", \n isActive=" + isActive +
                '}';
    }
}
