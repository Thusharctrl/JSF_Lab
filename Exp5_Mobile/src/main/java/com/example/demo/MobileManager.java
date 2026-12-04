package com.example.demo;

import java.util.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.*;

@Service
public class MobileManager {
    @Autowired
    MobileRepository repo;

    public List<Mobile> getAll() { return repo.findAll(); }
    
    public Optional<Mobile> get(Long id) { return repo.findById(id); }
    
    public void save(Mobile m) { repo.save(m); }
    
    public void delete(Long id) { repo.deleteById(id); }
    
    public boolean exists(Long id) { return repo.existsById(id); }
}
