package domain;
/*
    id: UUID [PK]
    flatRate: Double
    ratePerHour: Double
    vehicleType: enum [BIKE, CAR, EV]
    ruleType: enum [FLAT, HOURLY]
 */

import java.util.UUID;

public class PricingRules {

    private final UUID pricingRulesID;
    private final double flatRate;
    private final double ratePerHour;
    private final VehicleType vehicleType;

    public PricingRules(double flatRate, double ratePerHour, VehicleType vehicleType) {
        this.pricingRulesID = UUID.randomUUID();
        this.flatRate = flatRate;
        this.ratePerHour = ratePerHour;
        this.vehicleType = vehicleType;
    }

    public enum VehicleType{
        BIKE, CAR, EV
    }

    @Override
    public String toString() {
        return "PricingRule{" +
                " \n id=" + pricingRulesID +
                ", \n vehicleType=" + vehicleType +
                ", \n ratePerHour=" + ratePerHour +
                ", \n flatRate=" + flatRate +
                '}';
    }
}
