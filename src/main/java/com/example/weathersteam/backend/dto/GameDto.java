package com.example.weathersteam.backend.dto;

import com.example.weathersteam.backend.entities.Game;
import jakarta.annotation.Nullable;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GameDto {
    @Nullable
    private UUID id;

    private Long steamGameId;

    private String title;

    @Nullable
    private String imageUrl;

    @Nullable
    private String tags;

    public GameDto(Game game) {
        this.id = game.getId();
        this.steamGameId = game.getSteamGameId();
        this.title = game.getTitle();
        this.imageUrl = game.getImageUrl();
        this.tags = game.getTags();
    }
}
