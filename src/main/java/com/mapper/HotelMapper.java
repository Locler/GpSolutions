package com.mapper;

import com.dtos.response.HotelFullResponse;
import com.dtos.response.HotelShortResponse;
import com.entities.Address;
import com.entities.Hotel;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface HotelMapper {

    @Mapping(target = "address",
            expression = "java(formatAddress(hotel))")
    @Mapping(target = "phone",
            source = "contacts.phone")
    HotelShortResponse toShort(Hotel hotel);

    HotelFullResponse toFull(Hotel hotel);

    default String formatAddress(Hotel hotel) {

        Address a = hotel.getAddress();

        return a.getHouseNumber() + " " +
                a.getStreet() + ", " +
                a.getCity() + ", " +
                a.getPostCode() + ", " +
                a.getCountry();
    }
}
