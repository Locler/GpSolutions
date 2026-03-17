package com.service;

import com.entities.Hotel;
import com.mapper.HotelMapper;
import com.repository.HotelRepository;
import com.searchSpec.HotelSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HotelService {

    private final HotelRepository repository;

    private final HotelMapper mapper;

    @Autowired
    public HotelService(HotelRepository repository, HotelMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }
}
