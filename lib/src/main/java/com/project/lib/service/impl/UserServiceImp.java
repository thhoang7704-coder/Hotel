package com.project.lib.service.impl;

import java.util.Optional;

import org.springframework.data.repository.support.Repositories;
import org.springframework.stereotype.Service;

import com.project.lib.dto.UserDTO;
import com.project.lib.model.User;
import com.project.lib.repository.UserRepository;
import com.project.lib.service.UserService;

import jakarta.el.ELException;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserServiceImp implements UserService {
    private final UserRepository userRepository;

    @Override
    public User createUser(UserDTO userDTO) {
        try {
            User user = new User();
            user.setName(userDTO.getName());
            user.setAddress(userDTO.getAddress());
            user.setBirth(userDTO.getBirth());
            user.setPhoneNumber(userDTO.getPhoneNumber());
            user.setPassword(userDTO.getPassword());
            userRepository.save(user);
            return user;
        } catch (Exception e) {
            throw new RuntimeException("Không thể tạo user" + e.getMessage());
        }

    }

    @Override
    public User getById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("không thể tìm thấy User vơi id =" + id));
    }

    @Override
    public User updateUser(Long id, UserDTO userDTO) {
        try {
            User user = userRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("không thể tìm thấy User vơi id =" + id));
            user.setName(userDTO.getName());
            user.setAddress(userDTO.getAddress());
            user.setBirth(userDTO.getBirth());
            user.setPhoneNumber(userDTO.getPhoneNumber());
            user.setPassword(userDTO.getPassword());
            userRepository.save(user);
            return user;
        } catch (Exception e) {
            throw new RuntimeException("Không thể sua user" + e.getMessage());
        }
    }

    @Override
    public void deleteById(Long id) throws Exception {
        userRepository.deleteById(id);
    }

}
