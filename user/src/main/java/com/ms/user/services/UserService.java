package com.ms.user.services;

import com.ms.user.dtos.UserRecordDto;
import com.ms.user.dtos.UserResponseDto;
import com.ms.user.models.UserModel;
import com.ms.user.producers.UserProducer;
import com.ms.user.repositories.UserRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserProducer userProducer;

    public UserService(UserRepository userRepository, UserProducer userProducer) {
        this.userRepository = userRepository;
        this.userProducer = userProducer;
    }

    @Transactional
    public UserResponseDto save(UserRecordDto dto) {

        UserModel userModel = new UserModel();
        BeanUtils.copyProperties(dto, userModel);

        UserModel userSaved = userRepository.save(userModel);
        userProducer.publishMessageEmail(userSaved);
        return toResponse(userSaved);
    }

    public UserResponseDto toResponse(UserModel userModel) {
        return new UserResponseDto(
                userModel.getUserId(),
                userModel.getEmail(),
                userModel.getName()
        );
    }

}
