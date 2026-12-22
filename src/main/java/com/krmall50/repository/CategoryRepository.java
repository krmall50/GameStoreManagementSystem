package com.krmall50.repository;

import com.krmall50.model.Category;
import com.krmall50.model.Game;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

@Transactional
@Repository
public class CategoryRepository{
    private final SessionFactory sessionFactory;

    public CategoryRepository(SessionFactory sessionFactory){
        this.sessionFactory = sessionFactory;
    }
    public Category find(long id) {
        return sessionFactory.getCurrentSession().find(Category.class, id);
    }

    public Long save(Category entity) {
        sessionFactory.getCurrentSession().persist(entity);
        return entity.getId();
    }

    public Long remove(Category entity) {
        sessionFactory.getCurrentSession().remove(entity);
        return entity.getId();
    }

    public Long update(Category entity) {
        Category managed = sessionFactory.getCurrentSession().merge(entity);
        return managed.getId();
    }

    public List<Category> findAll() {
        return sessionFactory.getCurrentSession().createQuery("FROM Category", Category.class).list();
    }

    @Deprecated
    public void clearTable(){
        sessionFactory.getCurrentSession().createQuery("DELETE FROM Category", null);
    }
}
