package com.example.Tutorly.service.tutors;

import java.util.List;
import java.util.Map;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import com.example.Tutorly.dto.TutorsPageFiltersDTO;
import com.example.Tutorly.service.core.LanguageService;
import com.example.Tutorly.service.core.SpecializationService;
import com.example.Tutorly.service.core.TutorService;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class FilterDataService {

    private final TutorService tutorService;
    private final SpecializationService specializationService;
    private final LanguageService languageService;

    @Cacheable("tutorsFilters")
    public TutorsPageFiltersDTO getTutorFilters() {
        Map<String, Double> minMaxHourRate = tutorService.getMinMaxHourRate();
        List<String> countries = tutorService.getAllCountries();
        List<String> specializations = specializationService.getAllSpecializations();
        List<String> languages = languageService.getAllUniqueLanguages();

        double minRate = minMaxHourRate.getOrDefault("minRate", 0.0);
        double maxRate = minMaxHourRate.getOrDefault("maxRate", 0.0);

        return TutorsPageFiltersDTO.builder().minPrice(minRate)
                .maxPrice(maxRate)
                .countries(countries)
                .specializations(specializations)
                .languages(languages)
                .build();
    }
}
