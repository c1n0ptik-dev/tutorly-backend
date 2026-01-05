package com.example.Tutorly.repository.SpringDataRepositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.Tutorly.repository.entity.SpecializationEntity;

@Repository
public interface SpringDataSpecializationRepository extends JpaRepository<SpecializationEntity, Long> {
    @Query("SELECT s FROM SpecializationEntity s WHERE s.tutor.id IN :ids")
    public List<SpecializationEntity> getSpecializations(@RequestParam("ids") List<Long> ids);

    @Query(value = """
            SELECT DISTINCT specialization 
            FROM specialization 
            """, nativeQuery = true)
    List<String> getAllUniqueSpecializations();
}
