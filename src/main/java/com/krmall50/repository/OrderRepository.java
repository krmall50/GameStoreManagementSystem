package com.krmall50.repository;

import com.krmall50.model.Category;
import com.krmall50.model.Customer;
import com.krmall50.model.Game;
import com.krmall50.model.Order;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.Collections;
import java.util.List;

@Repository
public class OrderRepository{
    private final SessionFactory sessionFactory;

    public OrderRepository(@Autowired SessionFactory sessionFactory){
        this.sessionFactory = sessionFactory;
    }
    public Order find(long id) {
        return sessionFactory.getCurrentSession().find(Order.class, id);
    }

    public Long save(Order entity) {
        sessionFactory.getCurrentSession().persist(entity);
        return entity.getId();
    }

    public Long remove(Order entity) {
        Session session = sessionFactory.getCurrentSession();
        Order managed = session.find(Order.class, entity.getId());
        if(managed != null) {
            session.remove(managed);
            return managed.getId();
        }
        return null;
    }

    public Long update(Order entity) {
        Order managed = sessionFactory.getCurrentSession().merge(entity);
        return managed.getId();
    }
    public List<Order> findAll() {
        return sessionFactory.getCurrentSession().createQuery("FROM Order", Order.class).list();
    }
}
