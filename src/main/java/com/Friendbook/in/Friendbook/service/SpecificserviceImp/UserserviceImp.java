package com.Friendbook.in.Friendbook.service.SpecificserviceImp;

import com.Friendbook.in.Friendbook.dto.UserLoginReq;
import com.Friendbook.in.Friendbook.dto.UserRegisterReq;
import com.Friendbook.in.Friendbook.dto.UserResponseDto;
import com.Friendbook.in.Friendbook.model.User;
import com.Friendbook.in.Friendbook.repository.Userrepository;
import com.Friendbook.in.Friendbook.service.Specificservice.Userservice;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
@RequiredArgsConstructor
public  class UserserviceImp implements Userservice {


    private final Userrepository userrepository;

    @Override
    public UserResponseDto saveuser(UserRegisterReq request) {
        User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        String uniqueUsername = generateUniqueUsername(user);
        user.setUsername(uniqueUsername);

        User savedUser = userrepository.save(user);

        // Convert saved user to response DTO
        UserResponseDto response = new UserResponseDto();
        response.setUsername(savedUser.getUsername());
        response.setFullName(savedUser.getFullName());
        response.setEmail(savedUser.getEmail());

        return response;
    }

    @Override
    public boolean loginUser(UserLoginReq request) {
        String email = request.getEmail();
        String password = request.getPassword();
        Optional<User> user = userrepository.findByEmailAndPassword(email, password);
        return user.isPresent();
    }


    @Override
    public String generateUniqueUsername(User user) {
        String name = user.getFullName().trim();
        String base = name.length() >= 5
                ? name.substring(0, 5)
                : String.format("%-5s", name).replace(' ', 'X');

        base = base.substring(0, 1).toUpperCase() + base.substring(1).toLowerCase();

        String username;
        do {
            int number = (int)(Math.random() * 900) + 100; // 3-digit number
            username = base + number;
        } while (userrepository.existsByUsername(username)); // Ensure it's not taken

        return username;
    }
}
