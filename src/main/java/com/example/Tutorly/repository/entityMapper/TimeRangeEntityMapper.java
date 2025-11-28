package com.example.Tutorly.repository.entityMapper;

import org.springframework.stereotype.Component;

import com.example.Tutorly.domain.TimeRange;
import com.example.Tutorly.repository.entity.TimeRangeEntity;

@Component
public class TimeRangeEntityMapper {
    public TimeRangeEntity toEntity(TimeRange domain) {
        if (domain == null) {
            return null;
        }

        return TimeRangeEntity.builder().id(domain.getId()).start(domain.getStart()).end(domain.getEnd()).build();
    }

    public TimeRange toDomain(TimeRangeEntity entity) {
        if (entity == null) {
            return null;
        }

        return TimeRange.builder().id(entity.getId()).start(entity.getStart()).end(entity.getEnd()).build();
    }
}
