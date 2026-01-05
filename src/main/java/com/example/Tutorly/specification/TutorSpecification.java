package com.example.Tutorly.specification;

import java.util.ArrayList;
import java.util.List;
import org.springframework.data.jpa.domain.Specification;
import com.example.Tutorly.dto.request.TutorFiltersDTO;
import com.example.Tutorly.repository.entity.TutorEntity;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;

public class TutorSpecification {

    public static Specification<TutorEntity> filter(TutorFiltersDTO filter) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            predicates.add(cb.equal(root.get("accountStatus"), "VERIFIED"));
            predicates.add(cb.isNotNull(root.get("hourRate")));

            if (filter.getMaxPrice() != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("hourRate"), filter.getMaxPrice()));
            }

            if (filter.getCountry() != null) {
                predicates.add(cb.equal(root.get("location"), filter.getCountry()));
            }

            if (filter.getSpecialization() != null) {
                var join = root.join("specializations", JoinType.LEFT);
                predicates.add(cb.equal(join.get("specialization"), filter.getSpecialization()));
            }

            if (filter.getSpeaksLanguages() != null && !filter.getSpeaksLanguages().isEmpty()) {
                var join = root.join("languages", JoinType.LEFT);
                predicates.add(join.get("language").in(filter.getSpeaksLanguages()));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
