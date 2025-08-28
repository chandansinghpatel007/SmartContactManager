package com.csp.scm.payloads;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AlertMessage {
    private String alertMessage;
    @Builder.Default
    private AlertType alertType = AlertType.blue;
}
