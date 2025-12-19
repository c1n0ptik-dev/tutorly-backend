package com.example.Tutorly.repository.entityMapper;

import org.springframework.stereotype.Component;

import com.example.Tutorly.domain.Language;
import com.example.Tutorly.repository.entity.LanguageEntity;

@Component
public class LanguageEntityMapper {
    public Language toModel(LanguageEntity languageEntity) {
        return Language.builder().id(languageEntity.getId()).language(languageEntity.getLanguage())
                .proficiency(languageEntity.getProficiency()).build();
    }
}
