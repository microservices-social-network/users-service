package com.danielfrias.users_service.service;

import com.danielfrias.users_service.dto.PostDTO;
import com.danielfrias.users_service.dto.UserDTO;
import com.danielfrias.users_service.model.User;
import com.danielfrias.users_service.repository.IPostsAPI;
import com.danielfrias.users_service.repository.IUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService implements IUserService{

    @Autowired
    private IUserRepository userRepository;

    @Autowired
    private IPostsAPI postsAPI;

    @Override
    public UserDTO getUserAndPosts(Long user_id) {
        User user = userRepository.findById(user_id).orElse(null);
        List<PostDTO> postsList = postsAPI.getPostsByUserId(user_id);
        UserDTO userDTO = new UserDTO(user.getUser_id(), user.getName(),
                user.getLastname(), user.getCellphone(), postsList);
        return userDTO;
    }
}
