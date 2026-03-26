package com.workboard.backend.service;

import com.workboard.backend.dto.RegisterRequest;
import com.workboard.backend.dto.RegisterResponse;
import com.workboard.backend.entity.User;
import com.workboard.backend.exception.EmailAlreadyExistsExcept;
import com.workboard.backend.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService{

    private final UserRepository userrepository; // not a real object
    private final PasswordEncoder passwordEncoder;

    // bringing a running object here so we can use its methods
    public UserServiceImpl(UserRepository userrepository, PasswordEncoder passwordEncoder){
        this.userrepository = userrepository;
        this.passwordEncoder = passwordEncoder;
    }



    @Override
    public RegisterResponse registerUser(RegisterRequest request){
        if (userrepository.findByEmail(request.getEmail()).isPresent()){
            throw new EmailAlreadyExistsExcept("Email already exists");
        }
            User user = User.builder()
                    .name(request.getName())
                    .email(request.getEmail())
                    .password(passwordEncoder.encode(request.getPassword()))
                    .role("MEMBER")
                    .build();

            User savedUser = userrepository.save(user);

            // build the new response

             RegisterResponse newUser = RegisterResponse.builder()
                    .id(savedUser.getId())
                    .name(savedUser.getName())
                    .email(savedUser.getEmail())
                    .role(savedUser.getRole())
                    .createdAt(savedUser.getCreatedAt())
                    .build();

             return newUser;


    }
}
