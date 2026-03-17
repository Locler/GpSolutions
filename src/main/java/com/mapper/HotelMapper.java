package com.mapper;

import com.dtos.AddressDto;
import com.dtos.ArrivalTimeDto;
import com.dtos.ContactsDto;
import com.dtos.request.CreateHotelRequest;
import com.dtos.response.HotelFullResponse;
import com.dtos.response.HotelShortResponse;
import com.entities.Address;
import com.entities.ArrivalTime;
import com.entities.Contacts;
import com.entities.Hotel;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring")
public interface HotelMapper {

    @Mapping(target = "address", expression = "java(formatAddress(hotel))")
    @Mapping(target = "phone", expression = "java(hotel.getContacts() != null ? hotel.getContacts().getPhone() : null)")
    HotelShortResponse toShort(Hotel hotel);

    HotelFullResponse toFull(Hotel hotel);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "amenities", expression = "java(new ArrayList<>())")
    @Mapping(target = "address", source = "address")
    @Mapping(target = "contacts", source = "contacts")
    @Mapping(target = "arrivalTime", source = "arrivalTime")
    Hotel toEntity(CreateHotelRequest request);

    Address toAddress(AddressDto dto);
    Contacts toContacts(ContactsDto dto);
    ArrivalTime toArrivalTime(ArrivalTimeDto dto);

    default String formatAddress(Hotel hotel) {
        if (hotel == null || hotel.getAddress() == null) return "";
        Address a = hotel.getAddress();
        return a.getHouseNumber() + " " +
                a.getStreet() + ", " +
                a.getCity() + ", " +
                a.getPostCode() + ", " +
                a.getCountry();
    }
}