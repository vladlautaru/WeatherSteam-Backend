package com.example.weathersteam.backend.dto;

import com.example.weathersteam.backend.entities.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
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
