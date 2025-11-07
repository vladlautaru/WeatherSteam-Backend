package com.example.weathersteam.backend.dto;

import com.example.weathersteam.backend.entities.User;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto {
    private UUID id;

    private String name;

    private String password;

    private Long steamId;

    private String vanityUrlName;

    public UserDto(User user) {
        this.id = user.getId();
        this.name = user.getName();
        this.password = user.getPassword();
        this.steamId = user.getSteamId();
        this.vanityUrlName = user.getVanityUrlName();
    }
}
