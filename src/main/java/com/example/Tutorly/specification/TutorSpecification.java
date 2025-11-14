package com.example.Tutorly.specification;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import com.example.Tutorly.dto.request.TutorSearchFilter;
import com.example.Tutorly.repository.entity.TutorEntity;
import jakarta.persistence.criteria.Predicate;

public class TutorSpecification {

    public static Specification<TutorEntity> filter(TutorSearchFilter filter) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            predicates.add(cb.equal(root.get("accountStatus"), "VERIFIED"));

            if (filter.getPrice() != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("hourRate"), filter.getPrice()));
            }

            if (filter.getCountry() != null) {
                predicates.add(cb.equal(root.get("location"), filter.getCountry()));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
