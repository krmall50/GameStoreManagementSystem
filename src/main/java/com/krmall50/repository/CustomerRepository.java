package com.krmall50.repository;

import com.krmall50.model.Category;
import com.krmall50.model.Customer;
import com.krmall50.model.Game;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class CustomerRepository{
    private final SessionFactory sessionFactory;

    public CustomerRepository(SessionFactory sessionFactory){
        this.sessionFactory = sessionFactory;
    }
    public Customer find(long id) {
        return sessionFactory.getCurrentSession().find(Customer.class, id);
    }

    public Long save(Customer entity) {
        sessionFactory.getCurrentSession().persist(entity);
        return entity.getId();
    }

    public Long remove(Customer entity) {
        Session session = sessionFactory.getCurrentSession();
        Customer managed = session.find(Customer.class, entity.getId());
        if(managed != null) {
            session.remove(managed);
            return managed.getId();
        }
        return null;
    }

    public Long update(Customer entity) {
        Customer managed = sessionFactory.getCurrentSession().merge(entity);
        return managed.getId();
    }
    public List<Customer> findAll(){
        return sessionFactory.getCurrentSession().createQuery("FROM Customer", Customer.class).list();
    }
}
