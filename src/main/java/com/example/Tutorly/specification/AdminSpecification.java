package com.example.Tutorly.specification;

import java.util.ArrayList;
import java.util.List;
import org.springframework.data.jpa.domain.Specification;
import com.example.Tutorly.dto.request.AdminFilterDTO;
import com.example.Tutorly.repository.entity.TutorEntity;
import jakarta.persistence.criteria.Predicate;

public class AdminSpecification {
    public static Specification<TutorEntity> filter(AdminFilterDTO filter) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (filter.getStatus() != null) {
                predicates.add(cb.equal(root.get("accountStatus"), filter.getStatus()));
            }

            if (filter.getName() != null && !filter.getName().isEmpty()) {
                predicates.add(cb.like(root.get("fullName"), "%" + filter.getName().toLowerCase() + "%"));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}