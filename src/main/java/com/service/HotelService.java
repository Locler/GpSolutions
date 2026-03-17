package com.service;

import com.dtos.request.CreateHotelRequest;
import com.dtos.response.HotelFullResponse;
import com.dtos.response.HotelShortResponse;
import com.entities.Address;
import com.entities.ArrivalTime;
import com.entities.Contacts;
import com.entities.Hotel;
import com.mapper.HotelMapper;
import com.repository.AddressRepository;
import com.repository.ArrivalTimeRepository;
import com.repository.ContactsRepository;
import com.repository.HotelRepository;
import com.searchSpec.HotelSpecification;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HotelService {

    private final HotelRepository hotelRepository;
    private final AddressRepository addressRepository;
    private final ContactsRepository contactsRepository;
    private final ArrivalTimeRepository arrivalTimeRepository;
    private final HotelMapper mapper;

    @Transactional(readOnly = true)
    public List<HotelShortResponse> getAll() {
        return hotelRepository.findAll()
                .stream()
                .map(mapper::toShort)
                .toList();
    }

    @Transactional(readOnly = true)
    public HotelFullResponse getById(Long id) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Hotel with id=" + id + " not found"));

        return mapper.toFull(hotel);
    }

    @Transactional
    public HotelShortResponse create(CreateHotelRequest request) {
        validateCreate(request);


        Address address = mapper.toAddress(request.getAddress());
        address = addressRepository.save(address);

        Contacts contacts = mapper.toContacts(request.getContacts());
        contacts = contactsRepository.save(contacts);

        ArrivalTime arrivalTime = null;
        if (request.getArrivalTime() != null) {
            arrivalTime = mapper.toArrivalTime(request.getArrivalTime());
            arrivalTime = arrivalTimeRepository.save(arrivalTime);
        }


        Hotel hotel = mapper.toEntity(request);
        hotel.setAddress(address);
        hotel.setContacts(contacts);
        hotel.setArrivalTime(arrivalTime);

        if (hotel.getDescription() == null) {
            hotel.setDescription("");
        }

        Hotel saved = hotelRepository.save(hotel);

        return mapper.toShort(saved);
    }

    @Transactional(readOnly = true)
    public List<HotelShortResponse> search(String name, String brand, String city, String country, String amenity) {
        return hotelRepository.findAll(
                        HotelSpecification.search(name, brand, city, country, amenity))
                .stream()
                .map(mapper::toShort)
                .toList();
    }

    @Transactional
    public void addAmenities(Long id, List<String> amenities) {
        if (amenities == null || amenities.isEmpty()) {
            throw new IllegalArgumentException("Amenities list is empty");
        }

        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Hotel with id=" + id + " not found"));

        Set<String> unique = new HashSet<>();
        if (hotel.getAmenities() != null) {
            unique.addAll(hotel.getAmenities());
        }
        unique.addAll(amenities);

        hotel.setAmenities(new ArrayList<>(unique));
    }

    @Transactional(readOnly = true)
    public Map<String, Long> histogram(String param) {
        List<Hotel> hotels = hotelRepository.findAll();

        return switch (param.toLowerCase()) {
            case "brand" -> hotels.stream()
                    .filter(h -> h.getBrand() != null)
                    .collect(Collectors.groupingBy(
                            Hotel::getBrand,
                            Collectors.counting()
                    ));
            case "city" -> hotels.stream()
                    .filter(h -> h.getAddress() != null)
                    .collect(Collectors.groupingBy(
                            h -> h.getAddress().getCity(),
                            Collectors.counting()
                    ));
            case "country" -> hotels.stream()
                    .filter(h -> h.getAddress() != null)
                    .collect(Collectors.groupingBy(
                            h -> h.getAddress().getCountry(),
                            Collectors.counting()
                    ));
            case "amenities" -> hotels.stream()
                    .filter(h -> h.getAmenities() != null)
                    .flatMap(h -> h.getAmenities().stream())
                    .collect(Collectors.groupingBy(
                            a -> a,
                            Collectors.counting()
                    ));
            default -> throw new IllegalArgumentException("Unsupported histogram param: " + param);
        };
    }

    private void validateCreate(CreateHotelRequest request) {
        if (request.getName() == null || request.getName().isBlank()) {
            throw new IllegalArgumentException("Hotel name is required");
        }
        if (request.getAddress() == null) {
            throw new IllegalArgumentException("Address is required");
        }
        if (request.getContacts() == null) {
            throw new IllegalArgumentException("Contacts are required");
        }
        if (request.getArrivalTime() != null) {
            if (request.getArrivalTime().getCheckIn() != null
                    && request.getArrivalTime().getCheckOut() != null
                    && request.getArrivalTime().getCheckIn()
                    .isAfter(request.getArrivalTime().getCheckOut())) {
                throw new IllegalArgumentException("checkIn must be before checkOut");
            }
        }
    }
}