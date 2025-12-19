package com.example.Tutorly.specification;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import com.example.Tutorly.dto.request.TutorSearchFilter;
import com.example.Tutorly.repository.entity.TutorEntity;

import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;

public class TutorSpecification {

    public static Specification<TutorEntity> filter(TutorSearchFilter filter) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            predicates.add(cb.equal(root.get("accountStatus"), "VERIFIED"));
            predicates.add(cb.isNotNull(root.get("hourRate")));

            if (filter.getPrice() != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("hourRate"), filter.getPrice()));
            }

            if (filter.getCountry() != null) {
                predicates.add(cb.equal(root.get("location"), filter.getCountry()));
            }

            if (filter.getSpecializations() != null && !filter.getSpecializations().isEmpty()) {
                var join = root.join("specializations", JoinType.LEFT);
                predicates.add(join.get("specialization").in(filter.getSpecializations()));
            }

            if (filter.getAlsoSpeaks() != null && !filter.getAlsoSpeaks().isEmpty()) {
                var join = root.join("languages", JoinType.LEFT);
                predicates.add(join.get("language").in(filter.getAlsoSpeaks()));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
