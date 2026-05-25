package org.example.model.entity;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.example.model.enums.VehicleType;

@Builder
@Getter
@Setter
public class ParkingSpot {
    private String parkingSpotId;
    private VehicleType vehicleType;
    private int floorNumber;
    private String parkingSpotNumber;
}
