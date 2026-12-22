package com.krmall50.repository;

import com.krmall50.model.Game;
import com.krmall50.model.Inventory;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

@Repository
@Transactional
public class InventoryRepository{
    private final SessionFactory sessionFactory;

    public InventoryRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public Inventory find(long id) {
        return sessionFactory.getCurrentSession().find(Inventory.class, id);
    }

    public Long save(Inventory entity) {
        sessionFactory.getCurrentSession().persist(entity);
        return entity.getId();
    }

    public Long remove(Inventory entity) {
        sessionFactory.getCurrentSession().remove(entity);
        return entity.getId();
    }

    public Long update(Inventory entity) {
        Inventory managed = sessionFactory.getCurrentSession().merge(entity);
        return managed.getId();
    }

    public List<Inventory> findAll() {
        return sessionFactory.getCurrentSession().createQuery("FROM Inventory", Inventory.class).list();
    }
    public Inventory findByGame(Game game){
        return sessionFactory.getCurrentSession()
                .createQuery("FROM Inventory inv where inv.game = :game", Inventory.class).setParameter("game", game).getSingleResult();
    }
}
