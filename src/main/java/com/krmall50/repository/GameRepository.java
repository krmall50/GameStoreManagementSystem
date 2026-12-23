package com.krmall50.repository;

import com.krmall50.model.Category;
import com.krmall50.model.Customer;
import com.krmall50.model.Game;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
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
        Session session = sessionFactory.getCurrentSession();
        Game managed = session.find(Game.class, entity.getId());
        if(managed != null) {
            session.remove(managed);
            return managed.getId();
        }
        return null;
    }

    public Long update(Game entity) {
        Game managed = sessionFactory.getCurrentSession().merge(entity);
        return managed.getId();
    }

    public List<Game> findAll(){
        return sessionFactory.getCurrentSession().createQuery("FROM Game", Game.class).list();
    }

}
