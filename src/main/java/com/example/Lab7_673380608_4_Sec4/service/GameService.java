package com.example.Lab7_673380608_4_Sec4.service;

import com.example.Lab7_673380608_4_Sec4.model.Game;
import com.example.Lab7_673380608_4_Sec4.repository.GameRepository;
import com.example.Lab7_673380608_4_Sec4.strategy.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GameService {
    private final GameRepository repository;

    public GameService(GameRepository repository) {
        this.repository = repository;
    }

    public List<Game> getAllGames() { return repository.findAll(); }
    public void saveGame(Game game) { repository.save(game); }
    public Game getGameById(Long id) { return repository.findById(id).orElse(null); }
    public void deleteGame(Long id) { repository.deleteById(id); }

    public double calculateFinalPrice(Game game) {
        DiscountContext context = new DiscountContext();
        String type = game.getDiscountType();
        
        if (type != null && type.toUpperCase().contains("STUDENT")) {
            context.setStrategy(new StudentDiscountStrategy());
        } else if (type != null && type.toUpperCase().contains("SEASONAL")) {
            context.setStrategy(new SeasonalSaleStrategy());
        } else {
            context.setStrategy(new NoDiscountStrategy());
        }
        
        return context.executeStrategy(game.getPrice() != null ? game.getPrice() : 0.0);
    }
}