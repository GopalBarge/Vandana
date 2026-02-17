package com.vanni.us.response;


import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ErrorResponse {

    private boolean success;
    private String error;
    private String details;
    private LocalDateTime timestamp;
}
