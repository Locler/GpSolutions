package com.dtos.request;

import com.dtos.AddressDto;
import com.dtos.ArrivalTimeDto;
import com.dtos.ContactsDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateHotelRequest {

    @NotBlank
    @Size(max = 255)
    private String name;

    @Size(max = 1000)
    private String description;

    @NotBlank
    private String brand;

    @Valid
    @NotNull
    private AddressDto address;

    @Valid
    @NotNull
    private ContactsDto contacts;

    @Valid
    private ArrivalTimeDto arrivalTime;
}
