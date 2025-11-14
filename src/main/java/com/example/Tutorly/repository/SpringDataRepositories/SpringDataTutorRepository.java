package com.example.Tutorly.repository.SpringDataRepositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.example.Tutorly.repository.entity.TutorEntity;

@Repository
public interface SpringDataTutorRepository extends JpaRepository<TutorEntity, Long>, JpaSpecificationExecutor<TutorEntity>{


}
