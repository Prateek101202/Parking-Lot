package org.example.model.request;

import org.example.model.entity.Ticket;

import java.time.ZonedDateTime;

public class ExitRequest {
    private Ticket ticket;
    private ZonedDateTime exitTime;
}
