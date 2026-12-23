package com.krmall50.repository;

import com.krmall50.model.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

@Repository
public class OrderItemRepository {
    private final SessionFactory sessionFactory;

    public OrderItemRepository(@Autowired SessionFactory sessionFactory){
        this.sessionFactory = sessionFactory;
    }
    public OrderItem find(long id) {
        return sessionFactory.getCurrentSession().find(OrderItem.class, id);
    }
     public List<OrderItem> findByOrder(Order order){
        return sessionFactory.getCurrentSession()
                .createQuery("FROM OrderItem i where i.order = :order", OrderItem.class).setParameter("order", order).list();
     }
    public Long save(OrderItem entity) {
        sessionFactory.getCurrentSession().persist(entity);
        return entity.getId();
    }

    public Long remove(OrderItem entity) {
        Session session = sessionFactory.getCurrentSession();
        OrderItem managed = session.find(OrderItem.class, entity.getId());
        if(managed != null) {
            session.remove(managed);
            return managed.getId();
        }
        return null;
    }

    public Long update(OrderItem entity) {
        OrderItem managed = sessionFactory.getCurrentSession().merge(entity);
        return managed.getId();
    }

    public List<OrderItem> findAll() {
        return sessionFactory.getCurrentSession().createQuery("FROM OrderItem", OrderItem.class).list();
    }
}
