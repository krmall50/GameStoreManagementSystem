package com.krmall50.service;

import com.krmall50.model.Category;
import com.krmall50.model.Customer;
import com.krmall50.model.Game;
import com.krmall50.repository.GameRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GameServiceTest {
    @Mock
    GameRepository gameRepository;

    @InjectMocks
    GameService gameService;

    private Game game;

    @BeforeEach
    void setUp(){
        game = createGame();
    }

    Game createGame(){
        Game game = new Game();
        game.setTitle("test");
        game.setPrice(BigDecimal.ONE);
        game.setCategory(new Category());
        return game;
    }

    @Test
    void findTest(){
        game.setId(1L);

        when(gameRepository.find(1L)).thenReturn(game);
        Game foundGame = gameService.find(1L);

        assertNotNull(foundGame);
        assertEquals(game, foundGame);
    }
    @Test
    void saveTest(){
        when(gameRepository.save(game)).thenReturn(1L);
        Long savedId = gameService.save(game);

        assertEquals(1L, savedId);
    }
    @Test
    void removeTest(){
        game.setId(1L);

        when(gameRepository.remove(game)).thenReturn(1L);
        when(gameRepository.find(1L)).thenReturn(game);
        Long removedId = gameService.remove(game);

        assertEquals(1L, removedId);
    }

    @Test
    void updateTest(){
        game.setId(1L);

        when(gameRepository.update(game)).thenReturn(1L);
        when(gameRepository.find(1L)).thenReturn(game);
        Long updatedId = gameService.update(game);

        assertEquals(1L, updatedId);
    }

    @Test
    void findAllTest(){
        when(gameRepository.findAll()).thenReturn(new ArrayList<Game>());
        List<Game> games = gameService.findAll();

        assertEquals(new ArrayList<Game>(), games);
    }

    @Test
    void updateNonExistingTest(){
        game.setId(1L);
        when(gameRepository.find(game.getId())).thenReturn(null);

        Long id = gameService.update(game);

        assertNull(id);
    }

}