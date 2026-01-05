package com.example.Tutorly.repository;

import org.springframework.stereotype.Repository;

import com.example.Tutorly.domain.User;
import com.example.Tutorly.repository.SpringDataRepositories.SpringDataUserRepository;
import com.example.Tutorly.repository.entity.UserEntity;
import com.example.Tutorly.repository.entityMapper.UserEntityMapper;
import com.example.Tutorly.repository.interfaces.IUserRepository;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class UserRepository implements IUserRepository {

  private final SpringDataUserRepository springDataUserRepository;
  private final UserEntityMapper userEntityMapper;

  @Override
  public User findByEmail(String email) {
    UserEntity userEntity = springDataUserRepository.findByEmail(email);
    return userEntityMapper.userEntityToUser(userEntity);
  }

  @Override
  public User findById(Long id) {
    UserEntity userEntity = springDataUserRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("UserNotFound"));
    return userEntityMapper.userEntityToUser(userEntity);
  }

  @Override
  public void deleteAll() {
    springDataUserRepository.deleteAll();
  }
}
