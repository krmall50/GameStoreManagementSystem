package com.krmall50.repository;

import com.krmall50.model.Game;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class GameRepository {
    private final SessionFactory sessionFactory;

    public GameRepository(@Autowired SessionFactory sessionFactory){
        this.sessionFactory = sessionFactory;
    }

    public Game find(Long id) {
        return sessionFactory.getCurrentSession().find(Game.class, id);
    }

    public Long save(Game entity) {
        sessionFactory.getCurrentSession().persist(entity);
        return entity.getId();
    }

    public Long remove(Game entity) {
        sessionFactory.getCurrentSession().remove(entity);
        return entity.getId();
    }

    public Long update(Game entity) {
        sessionFactory.getCurrentSession().merge(entity);
        return entity.getId();
    }

    public List<Game> findAll(){
        return sessionFactory.getCurrentSession().createQuery("FROM Game", Game.class).list();
    }
    @Deprecated
    public void clearTable(){
        sessionFactory.getCurrentSession().createQuery("DELETE FROM Game", null);
    }

}
