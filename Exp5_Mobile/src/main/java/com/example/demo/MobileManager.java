package com.example.demo;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MobileManager {

    @Autowired
    MobileRepository repo;

    public List<Mobile> getAll() {
        return repo.findAll();
    }

    public Mobile get(Long id) {
        return repo.findById(id).get();
    }

    public void save(Mobile m) {
        repo.save(m);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public boolean exists(Long id) {
        return repo.existsById(id);
    }
}
