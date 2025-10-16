package com.example.Tutorly.repository;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.example.Tutorly.entity.User;
import com.example.Tutorly.repository.SpringDataRepositories.SpringDataUserRepository;
import com.example.Tutorly.repository.interfaces.IUserRepository;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class UserRepository implements IUserRepository {

  private final SpringDataUserRepository springDataUserRepository;

  @Override
  public Optional<User> findByEmail(String email) {
    return springDataUserRepository.findByEmail(email);
  }
}
