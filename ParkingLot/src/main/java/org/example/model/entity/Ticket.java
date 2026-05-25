package org.example.model.entity;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.example.model.enums.PricingStrategy;

import java.time.ZonedDateTime;
import java.util.UUID;

@Getter
@Builder
@Setter
public class Ticket {
    private UUID ticketId;
    private String parkingSpotId;
    private ZonedDateTime activeFrom;
    private ZonedDateTime activeTill;
    private PricingStrategy pricingStrategy;
    private String gateId;
}
