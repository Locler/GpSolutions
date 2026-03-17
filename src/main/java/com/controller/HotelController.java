package com.controller;

import com.dtos.request.CreateHotelRequest;
import com.dtos.response.HotelFullResponse;
import com.dtos.response.HotelShortResponse;
import com.service.HotelService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/property-view")
@RequiredArgsConstructor
public class HotelController {

    private final HotelService service;

    @GetMapping("/hotels")
    public ResponseEntity<List<HotelShortResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/hotels/{id}")
    public ResponseEntity<HotelFullResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping("/hotels")
    public ResponseEntity<HotelShortResponse> create(@RequestBody @Valid CreateHotelRequest request) {
        return ResponseEntity.ok(service.create(request));
    }

    @GetMapping("/search")
    public ResponseEntity<List<HotelShortResponse>> search(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String brand,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String country,
            @RequestParam(required = false) String amenity
    ) {
        return ResponseEntity.ok(service.search(name, brand, city, country, amenity));
    }

    @PostMapping("/hotels/{id}/amenities")
    public ResponseEntity<Void> addAmenities(
            @PathVariable Long id,
            @RequestBody List<String> amenities
    ) {
        service.addAmenities(id, amenities);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/histogram/{param}")
    public ResponseEntity<Map<String, Long>> histogram(@PathVariable String param) {
        return ResponseEntity.ok(service.histogram(param));
    }

}
