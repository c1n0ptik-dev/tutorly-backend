package com.example.Tutorly.repository;

import org.springframework.stereotype.Repository;

import com.example.Tutorly.entity.User;
import com.example.Tutorly.repository.interfaces.IUserRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@Repository
@Transactional
public class UserRepository implements IUserRepository{
    
    @PersistenceContext
    private EntityManager em;

    public void save(User user){
        em.persist(user);
    }
}
