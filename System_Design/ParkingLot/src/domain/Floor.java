package domain;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Floor {

    private final UUID floorId;
    private final int floorNumber;
    private List<ParkingSlot> slots;

    public Floor (int floorNumber){
        this.floorId = UUID.randomUUID();
        this.floorNumber = floorNumber;
        this.slots = new ArrayList<>();
    }

    @Override
    public String toString() {
        return "Floor{" +
                " \n id=" +floorId +
                ", \n floorNumber=" + floorNumber +
                ", \n totalSlots=" + slots.size()
                +"\n}";
    }
}
