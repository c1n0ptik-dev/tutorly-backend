package com.example.Tutorly.repository;

import org.springframework.stereotype.Repository;
import com.example.Tutorly.domain.User;
import com.example.Tutorly.dto.request.UpdateProfileDTO;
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
    UserEntity userEntity = springDataUserRepository.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("UserNotFound"));
    return userEntityMapper.userEntityToUser(userEntity);
  }

  @Override
  public void deleteAll() {
    springDataUserRepository.deleteAll();
  }

  @Override
  public User save(User user) {
    UserEntity entity = userEntityMapper.userToUserEntity(user);
    return userEntityMapper.userEntityToUser(springDataUserRepository.save(entity));
  }

  @Override
  public User updateUser(String email, UpdateProfileDTO updateProfileDTO) {
    UserEntity enitiy = springDataUserRepository.findByEmail(email);
    if (updateProfileDTO.getFullName() != null) {
      enitiy.setFullName(updateProfileDTO.getFullName());
    }
    if (updateProfileDTO.getPhoneNumber() != null) {
      enitiy.setPhoneNumber(updateProfileDTO.getPhoneNumber());
    }
    if (updateProfileDTO.getTimeZone() != null) {
      enitiy.setTimeZone(updateProfileDTO.getTimeZone());
    }
    if (updateProfileDTO.getPhotoUrl() != null) {
      enitiy.setPhotoUrl(updateProfileDTO.getPhotoUrl());
    }
    return userEntityMapper.userEntityToUser(springDataUserRepository.save(enitiy));
  }

  public String getRole(String email) {
    return springDataUserRepository.getRole(email);
  }
  // @Override
  // public User updateEmail(String newEmail, String currentEmail) {
  // UserEntity entity = springDataUserRepository.findByEmail(currentEmail);
  // entity.setEmail(newEmail);
  // return
  // userEntityMapper.userEntityToUser(springDataUserRepository.save(entity));
  // }
}
