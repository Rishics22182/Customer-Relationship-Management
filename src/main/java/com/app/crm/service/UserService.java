package com.app.crm.service;
import com.app.crm.dto.UserRequestDTO;
import com.app.crm.dto.UserResponseDTO;
import com.app.crm.model.User;
import com.app.crm.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class UserService implements UserDetailsService {
    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepo.findByUsername(username).orElseThrow(()-> new UsernameNotFoundException("User Not Found !"));
    }


    public UserResponseDTO addUser(UserRequestDTO dto) {
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        userRepo.save(user);
        return mapToResponseDTO(user);
    }

    public List<UserResponseDTO> getAllUsers() {
        List<User> users = userRepo.findAll();

        List<UserResponseDTO> dtoList = new ArrayList<>();
        for (User user : users) {
            UserResponseDTO dto = mapToResponseDTO(user);
            dtoList.add(dto);
        }
        return dtoList;
    }

    private UserResponseDTO mapToResponseDTO (User user){
        if(user == null) return null;

        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        return dto;
    }
}
