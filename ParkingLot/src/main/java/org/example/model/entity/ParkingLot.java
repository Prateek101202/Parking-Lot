package org.example.model.entity;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.example.model.enums.VehicleType;

import java.util.List;
import java.util.Map;

@Builder
@Getter
@Setter
public class ParkingLot {
    private int floorNumber;
    private Map<VehicleType, List<ParkingSpot>> parkingSpots;
}
