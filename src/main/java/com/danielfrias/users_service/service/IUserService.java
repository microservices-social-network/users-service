package com.danielfrias.users_service.service;

import com.danielfrias.users_service.dto.UserDTO;

public interface IUserService {
    public UserDTO getUserAndPosts(Long user_id);
}
