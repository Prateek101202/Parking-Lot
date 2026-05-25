package org.example.model.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.example.model.enums.ExitStatus;

import java.math.BigDecimal;

@Builder
@Setter
@Getter
public class ExitResponse {
    private String ticketId;
    private ExitStatus exitStatus;
    private String failureReason;
    private BigDecimal price;
}
