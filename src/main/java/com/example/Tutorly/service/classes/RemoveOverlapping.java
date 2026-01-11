package com.example.Tutorly.service.classes;

import java.util.List;

import org.springframework.stereotype.Service;
import com.example.Tutorly.enums.ClassStatus;
import com.example.Tutorly.service.core.ClassService;
import lombok.AllArgsConstructor;
import com.example.Tutorly.domain.Class;

@Service
@AllArgsConstructor
public class RemoveOverlapping {
    private final ClassService classService;

    public void remove(Class bookedClass) {
        List<Class> classes = classService.getOverlappingClasses(bookedClass.getDate(), bookedClass.getStartTime(), bookedClass.getEndTime(),
                bookedClass.getTutor().getId(), bookedClass.getId());

        classes.forEach(c -> c.setStatus(ClassStatus.CANCELED));

        classService.saveListClasses(classes);
    }
}