package com.dtos.response;

import com.entities.Address;
import com.entities.ArrivalTime;
import com.entities.Contacts;
import lombok.Data;

import java.util.List;

@Data
public class HotelFullResponse {

    private Long id;

    private String name;

    private String description;

    private String brand;

    private Address address;

    private Contacts contacts;

    private ArrivalTime arrivalTime;

    private List<String> amenities;
}
