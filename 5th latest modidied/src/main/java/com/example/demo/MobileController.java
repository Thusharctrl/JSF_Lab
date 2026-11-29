package com.example.demo;

import org.springframework.beans.factory.annotation.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/mobile")
public class MobileController {
    @Autowired
    MobileRepository repo;

    @GetMapping
    public List<Mobile> all() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> one(@PathVariable Long id) {
        Mobile m = repo.findById(id).orElse(null);
        if (m == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(m);
    }

    @PostMapping
    public ResponseEntity<Mobile> add(@RequestBody Mobile m) {
        m.setId(null);
        return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(m));
    }

    // Keep the lecturer's PUT /mobile format: send the ID in the JSON body.
    @PutMapping
    public ResponseEntity<?> update(@RequestBody Mobile m) {
        if (m.getId() == null || !repo.existsById(m.getId()))
            return ResponseEntity.notFound().build();
        return ResponseEntity.ok(repo.save(m));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
