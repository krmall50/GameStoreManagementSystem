package com.krmall50.repository;

import com.krmall50.model.Game;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@org.springframework.stereotype.Repository
public class GameRepository {
    private final SessionFactory sessionFactory;

    public GameRepository(@Autowired SessionFactory sessionFactory){
        this.sessionFactory = sessionFactory;
    }

    @Transactional
    public Game find(long id) {
        return sessionFactory.getCurrentSession().find(Game.class, id);
    }

    @Transactional
    public long save(Game entity) {
        sessionFactory.getCurrentSession().persist(entity);
        return entity.getId();
    }

    @Transactional
    public long remove(Game entity) {
        sessionFactory.getCurrentSession().remove(entity);
        return entity.getId();
    }

    public long update(Game entity) {
        return 0;
    }
}
