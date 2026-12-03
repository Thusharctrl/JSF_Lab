package com.example.demo;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
public class AppController {

    @Autowired
    MobileManager manager;

    @GetMapping("/mobile")
    public List<Mobile> getAll() {
        return manager.getAll();
    }

    @GetMapping("/mobile/{id}")
    public ResponseEntity<Mobile> get(@PathVariable Long id) {
        try {
            return new ResponseEntity<>(manager.get(id), HttpStatus.OK);
        }
        catch (NoSuchElementException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/mobile")
    public void add(@RequestBody Mobile m) {
        manager.save(m);
    }

   @PutMapping("/mobile")
    public ResponseEntity<Mobile> update(@RequestBody Mobile m) {

    if (!manager.exists(m.getId()))
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    manager.save(m);
    return new ResponseEntity<>(HttpStatus.OK);
}

    @DeleteMapping("/mobile/{id}")
    public ResponseEntity<Mobile> delete(@PathVariable Long id) {
        if (manager.exists(id)) {
            manager.delete(id);
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
