package org.example.model.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.example.model.enums.BookingStatus;
import org.example.model.entity.Ticket;

@Builder
@Getter
@Setter
public class BookingResponse {
    private BookingStatus bookingStatus;
    private String failureReason;
    private Ticket bookingTicket;
}
