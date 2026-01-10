package com.example.Tutorly.repository.entityMapper;

import org.mapstruct.Mapper;

import com.example.Tutorly.domain.User;
import com.example.Tutorly.repository.entity.UserEntity;

@Mapper(componentModel = "spring")
public interface UserEntityMapper {

    default UserEntity userToUserEntity(User user) {
        if (user == null) {
            return null;
        }

        return UserEntity.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .password(user.getPassword())
                .photoUrl(user.getPhotoUrl())
                .phoneNumber(user.getPhoneNumber())
                .timeZone(user.getTimeZone())
                .lastLogin(user.getLastLogin())
                .createdAt(user.getCreatedAt())
                .build();
    }

    default User userEntityToUser(UserEntity userEntity) {
        if (userEntity == null) {
            return null;
        }

        return User.builder()
                .id(userEntity.getId())
                .fullName(userEntity.getFullName())
                .email(userEntity.getEmail())
                .password(userEntity.getPassword())
                .photoUrl(userEntity.getPhotoUrl())
                .phoneNumber(userEntity.getPhoneNumber())
                .timeZone(userEntity.getTimeZone())
                .lastLogin(userEntity.getLastLogin())
                .createdAt(userEntity.getCreatedAt())
                .build();
    }
}
