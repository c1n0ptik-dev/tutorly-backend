package com.example.Tutorly.service.core;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Tutorly.repository.interfaces.ILanguageRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class LanguageService {
    private ILanguageRepository languageRepository;

    public List<String> getAllUniqueLanguages(){
        return languageRepository.getAllUniqueLanguages();
    }
}
