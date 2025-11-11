package com.example.weathersteam.backend.controllers;

import com.example.weathersteam.backend.dto.GameDto;
import com.example.weathersteam.backend.services.GameService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/games")
@AllArgsConstructor
public class GameController {
    private final GameService gameService;

    @PostMapping
    public ResponseEntity<GameDto> addgame(@RequestBody GameDto gameDto) {
        GameDto addedGame = gameService.addGame(gameDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(addedGame);
    }
}
