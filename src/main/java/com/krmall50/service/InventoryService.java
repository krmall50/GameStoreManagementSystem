package com.krmall50.service;

import com.krmall50.model.Category;
import com.krmall50.model.Game;
import com.krmall50.model.Inventory;
import com.krmall50.repository.GameRepository;
import com.krmall50.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class InventoryService {
    private final InventoryRepository inventoryRepository;

    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    public Long save(Inventory inventory){
        if(inventory == null) return null;
        if(inventory.getGame() == null) return null;
        if(inventory.getQuantity() == null) return null;
        return inventoryRepository.save(inventory);

    }
    public Inventory find(Long id){
        return inventoryRepository.find(id);
    }
    public Long remove(Inventory inventory){
        if(!exists(inventory)) return null;
        return inventoryRepository.remove(inventory);
    }
    public Inventory findByGame(Game game){
        return inventoryRepository.findByGame(game);
    }
    public Long update(Inventory inventory){
        if(!exists(inventory)) return null;
        return inventoryRepository.update(inventory);
    }
    public List<Inventory> findAll(){
        return inventoryRepository.findAll();
    }
    protected boolean exists(Inventory inventory){
        if(inventory == null) return false;
        Inventory inventory1 = inventoryRepository.find(inventory.getId());
        if (inventory1 == null) return false;
        return inventory1.getId() == inventory.getId();
    }
}
