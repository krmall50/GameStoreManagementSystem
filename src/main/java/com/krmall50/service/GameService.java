package com.krmall50.service;

import com.krmall50.model.Category;
import com.krmall50.model.Game;
import com.krmall50.repository.GameRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class GameService {
    private final GameRepository gameRepository;
    public GameService(@Autowired GameRepository gameRepository){
        this.gameRepository = gameRepository;
    }
    public Long save(Game game){
        if (game == null) return null;
        if (game.getTitle() == null) return null;
        if (game.getPrice() == null) return null;
        if (game.getCategory() == null) return null;
        return gameRepository.save(game);
    }
    public Game find(Long id){
        return gameRepository.find(id);
    }
    public Long remove(Game game){
        if(!exists(game)) return null;
        return gameRepository.remove(game);
    }
    public Long update(Game game){
        if(!exists(game)) return null;
        return gameRepository.update(game);
    }
    public List<Game> findAll(){
        return gameRepository.findAll();
    }
    protected boolean exists(Game game){
        if(game == null) return false;
        Game game1 = gameRepository.find(game.getId());
        if (game1 == null) return false;
        return game1.getId() == game.getId();
    }
}
