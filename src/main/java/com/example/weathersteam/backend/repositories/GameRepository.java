package com.example.weathersteam.backend.repositories;

import com.example.weathersteam.backend.entities.Game;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface GameRepository extends CrudRepository<Game, UUID> {
}
