package com.example.Tutorly.repository.SpringDataRepositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.Tutorly.repository.entity.LanguageEntity;

@Repository
public interface SpringDataLanguageRepository extends JpaRepository<LanguageEntity, Long> {
    @Query(value = """
            SELECT DISTINCT language
            FROM spoken_language
            """, nativeQuery = true)
    public List<String> getAllUniqueLanguages();
}
