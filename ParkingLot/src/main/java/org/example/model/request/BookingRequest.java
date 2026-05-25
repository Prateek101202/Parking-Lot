package org.example.model.request;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.example.model.entity.Vehicle;

@Getter
@Setter
@Builder
public class BookingRequest {
    private Vehicle vehicle;
    private int floorNumber;
    private String parkingSpotNumber;
}
