package com.dtos.response;

import lombok.Data;

@Data
public class HotelShortResponse {

    private Long id;

    private String name;

    private String description;

    private String address;

    private String phone;
}
