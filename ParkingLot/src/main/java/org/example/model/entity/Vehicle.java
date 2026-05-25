package org.example.model.entity;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.example.model.enums.VehicleType;

@Builder
@Getter
@Setter
public class Vehicle {
    private String vehicleNumber;
    private VehicleType vehicleType;
}
