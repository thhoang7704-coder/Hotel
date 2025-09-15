package com.project.lib.service;

import java.util.Optional;

import com.project.lib.dto.UserDTO;
import com.project.lib.model.User;

public interface UserService {
    User createUser(UserDTO userDTO);

    User getById(Long id);

    void deleteById(Long id) throws Exception;

    User updateUser(Long id, UserDTO userDTO) throws Exception;
}
