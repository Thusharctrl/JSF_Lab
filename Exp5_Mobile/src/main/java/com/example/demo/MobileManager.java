package com.example.demo;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MobileManager {

    @Autowired
    private MobileRepository repository;

    public List<Mobile> getAllMobile() {
        return repository.findAll();
    }

    public Optional<Mobile> getMobileById(Long id) {
        return repository.findById(id);
    }

    public Mobile saveMobile(Mobile mobile) {
        return repository.save(mobile);
    }

    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    public void deleteMobile(Long id) {
        repository.deleteById(id);
    }
}
