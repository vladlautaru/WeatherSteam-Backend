package com.example.weathersteam.backend.services;

import com.example.weathersteam.backend.dto.GameDto;
import com.example.weathersteam.backend.entities.Game;
import com.example.weathersteam.backend.repositories.GameRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class GameService {
    private GameRepository gameRepository;

    @Transactional
    public GameDto addGame(GameDto gameDto) {
        Game game = Game.builder()
                .title(gameDto.getTitle())
                .steamGameId(gameDto.getSteamGameId())
                .imageUrl(gameDto.getImageUrl())
                .tags(gameDto.getTags())
                .build();

        Game addedGame = gameRepository.save(game);

        return new GameDto(addedGame);
    }
}
