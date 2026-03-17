package com.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalTime;

@Data
public class ArrivalTimeDto {

    @NotNull
    private LocalTime checkIn;

    @NotNull
    private LocalTime checkOut;

}
