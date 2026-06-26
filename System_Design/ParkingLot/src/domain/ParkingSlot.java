package domain;

/*
        id: UUID [PK]
        floor: int
        type: Enum [BIKE, CAR, EV]
        isOccupied: String boolean
 */

import java.util.UUID;

public class ParkingSlot {

    private final UUID id;
    private final int floor;
    private final Vehicle.VehicleType slotType;
    private final boolean isOccupied;

    public ParkingSlot(boolean isOccupied, int floor, Vehicle.VehicleType slotType){
        this.id = UUID.randomUUID();
        this.floor = floor;
        this.slotType = slotType;
        this.isOccupied = isOccupied;
    }

    @Override
    public String toString() {
        return "ParkingSlot{"
                + " \n id=" + id
                + ", \n Floor=" + floor
                + ", \n slotType=" + slotType
                + ", \n isOccupied=" + isOccupied
                +"}";
    }
}
