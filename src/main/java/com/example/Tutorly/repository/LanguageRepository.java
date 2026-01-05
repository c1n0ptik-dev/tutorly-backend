package com.example.Tutorly.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.Tutorly.repository.SpringDataRepositories.SpringDataLanguageRepository;
import com.example.Tutorly.repository.interfaces.ILanguageRepository;

import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor
public class LanguageRepository implements ILanguageRepository {
    private final SpringDataLanguageRepository springDataLanguageRepository;

    @Override
    public List<String> getAllUniqueLanguages(){
        return springDataLanguageRepository.getAllUniqueLanguages();
    }
}
