package com.example.demo;

import java.util.*;
import org.springframework.beans.factory.annotation.*;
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
        return ResponseEntity.of(manager.get(id));
    }

    @PostMapping("/mobile")
    public void add(@RequestBody Mobile m) {
        manager.save(m);
    }

    @PutMapping("/mobile")
    public ResponseEntity<Void> update(@RequestBody Mobile m) {
        if (m.getId() == null || !manager.exists(m.getId()))
            return ResponseEntity.notFound().build();

        manager.save(m);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/mobile/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!manager.exists(id))
            return ResponseEntity.notFound().build();

        manager.delete(id);
        return ResponseEntity.ok().build();
    }
}
