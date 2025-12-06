/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ujianrpl2.dao;

import com.mycompany.ujianrpl2.entity.Todo;
import java.util.List;

public interface TodoDAO {
    void save(Todo todo);
    void update(Todo todo);
    void delete(int id);
    Todo getById(int id);
    List<Todo> getAll();
    List<Todo> search(String keyword);
}
