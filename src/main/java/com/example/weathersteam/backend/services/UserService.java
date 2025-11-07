package com.example.weathersteam.backend.services;

import com.example.weathersteam.backend.dto.UserDto;
import com.example.weathersteam.backend.entities.User;
import com.example.weathersteam.backend.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
@AllArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public List<UserDto> getAllUsers() {
        Iterable<User> users = userRepository.findAll();

        return StreamSupport.stream(users.spliterator(), false)
                .map(UserDto::new)
                .collect(Collectors.toList());
    }

    public UserDto registerUser(UserDto userDto) {
        User user = User.builder()
                .name(userDto.getName())
                .password(passwordEncoder.encode(userDto.getPassword()))
                .steamId(userDto.getSteamId())
                .vanityUrlName(userDto.getVanityUrlName())
                .build();

        User savedUser = userRepository.save(user);

        return new UserDto(savedUser);
    }
}
