package com.krmall50.service;

import com.krmall50.model.Category;
import com.krmall50.model.Game;
import com.krmall50.repository.GameRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GameServiceTest {
    @Mock
    GameRepository gameRepository;

    @InjectMocks
    GameService gameService;

    @Test
    void findTest(){
        Game game = new Game();
        game.setId(1L);

        when(gameRepository.find(1L)).thenReturn(game);
        Game foundGame = gameService.find(1L);

        assertNotNull(foundGame);
        assertEquals(game, foundGame);
    }

}