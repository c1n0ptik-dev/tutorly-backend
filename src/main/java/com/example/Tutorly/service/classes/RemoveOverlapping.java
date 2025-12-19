package com.example.Tutorly.service.classes;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Tutorly.dto.ClassDTO;
import com.example.Tutorly.enums.ClassStatus;
import com.example.Tutorly.service.core.ClassService;

import lombok.AllArgsConstructor;
import com.example.Tutorly.domain.Class;

@Service
@AllArgsConstructor
public class RemoveOverlapping {
    private final ClassService classService;

    public void remove(ClassDTO dto) {
        List<Class> classes = classService.getOverlappingClasses(dto.getDate(), dto.getStartTime(), dto.getEndTime(),
                dto.getTutorId());

        classes.forEach(c -> c.setStatus(ClassStatus.UNAVAILIABLE));

        classService.saveListClasses(classes);
    }
}
