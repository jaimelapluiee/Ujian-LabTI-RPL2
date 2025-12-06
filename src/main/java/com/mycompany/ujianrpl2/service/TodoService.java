/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ujianrpl2.service;

/**
 *
 * @author USER
 */
import com.mycompany.ujianrpl2.dao.TodoDAO;
import com.mycompany.ujianrpl2.entity.Todo;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TodoService {

    @Autowired
    private TodoDAO dao;

    public List<Todo> getAll() { return dao.getAll(); }

    public void save(Todo t) { dao.save(t); }

    public void update(Todo t) { dao.update(t); }

    public void delete(int id) { dao.delete(id); }

    public List<Todo> search(String key) { return dao.search(key); }
}
