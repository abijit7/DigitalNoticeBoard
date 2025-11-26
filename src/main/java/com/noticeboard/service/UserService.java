package com.noticeboard.service;
import com.noticeboard.dto.*;
import com.noticeboard.model.User;
import com.noticeboard.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired private UserRepository userRepo;

    public UserResponseDTO register(RegisterDTO dto) {
        if(userRepo.findByEmail(dto.getEmail()) != null) return null;
        User user = new User();
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setRole("USER");
        User saved = userRepo.save(user);
        return new UserResponseDTO(saved.getId(), saved.getEmail(), saved.getRole());
    }

    public UserResponseDTO login(LoginDTO dto) {
        User user = userRepo.findByEmail(dto.getEmail());
        if(user != null && user.getPassword().equals(dto.getPassword())) {
            return new UserResponseDTO(user.getId(), user.getEmail(), user.getRole());
        }
        return null;
    }
}