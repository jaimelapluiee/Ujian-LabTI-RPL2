/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ujianrpl2.dao;

/**
 *
 * @author USER
 */
import com.mycompany.ujianrpl2.config.HibernateConfig;
import com.mycompany.ujianrpl2.entity.Todo;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;

@Repository
public class TodoDAOImpl implements TodoDAO {

    @Override
    public void save(Todo todo) {
        Session s = HibernateConfig.getSessionFactory().openSession();
        Transaction t = s.beginTransaction();
        s.save(todo);
        t.commit();
        s.close();
    }

    @Override
    public void update(Todo todo) {
        Session s = HibernateConfig.getSessionFactory().openSession();
        Transaction t = s.beginTransaction();
        s.update(todo);
        t.commit();
        s.close();
    }

    @Override
    public void delete(int id) {
        Session s = HibernateConfig.getSessionFactory().openSession();
        Transaction t = s.beginTransaction();
        Todo todo = s.get(Todo.class, id);
        if (todo != null) s.delete(todo);
        t.commit();
        s.close();
    }

    @Override
    public Todo getById(int id) {
        Session s = HibernateConfig.getSessionFactory().openSession();
        Todo todo = s.get(Todo.class, id);
        s.close();
        return todo;
    }

    @Override
    public List<Todo> getAll() {
        Session s = HibernateConfig.getSessionFactory().openSession();
        List<Todo> list = s.createQuery("from Todo", Todo.class).list();
        s.close();
        return list;
    }

    @Override
    public List<Todo> search(String keyword) {
        Session s = HibernateConfig.getSessionFactory().openSession();
        List<Todo> list = s.createQuery(
                "from Todo where judul like :key or deskripsi like :key",
                Todo.class
        ).setParameter("key", "%" + keyword + "%").list();

        s.close();
        return list;
    }
}
