package com.searchSpec;

import com.entities.Hotel;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class HotelSpecification {

    public static Specification<Hotel> search(
            String name,
            String brand,
            String city,
            String country,
            String amenity
    ) {

        return (root, query, cb) -> {

            List<Predicate> predicates = new ArrayList<>();

            query.distinct(true);

            if (name != null && !name.isBlank()) {
                predicates.add(
                        cb.like(
                                cb.lower(root.get("name")),
                                "%" + name.toLowerCase() + "%"
                        )
                );
            }

            if (brand != null && !brand.isBlank()) {
                predicates.add(
                        cb.equal(
                                cb.lower(root.get("brand")),
                                brand.toLowerCase()
                        )
                );
            }

            if (city != null && !city.isBlank()) {
                predicates.add(
                        cb.equal(
                                cb.lower(root.get("address").get("city")),
                                city.toLowerCase()
                        )
                );
            }

            if (country != null && !country.isBlank()) {
                predicates.add(
                        cb.equal(
                                cb.lower(root.get("address").get("country")),
                                country.toLowerCase()
                        )
                );
            }

            if (amenity != null && !amenity.isBlank()) {

                Join<Hotel, String> amenitiesJoin = root.join("amenities");

                predicates.add(
                        cb.equal(
                                cb.lower(amenitiesJoin),
                                amenity.toLowerCase()
                        )
                );
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}