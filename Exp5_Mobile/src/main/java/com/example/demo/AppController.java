package com.example.demo;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AppController {

    @Autowired
    private MobileManager manager;

    @GetMapping("/mobile")
    public List<Mobile> listAllMobile() {
        return manager.getAllMobile();
    }

    @GetMapping("/mobile/{id}")
    public ResponseEntity<?> getMobile(@PathVariable Long id) {
        Optional<Mobile> mobile = manager.getMobileById(id);
        if (mobile.isPresent()) {
            return ResponseEntity.ok(mobile.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Mobile not found"));
    }

    @PostMapping("/mobile")
    public ResponseEntity<Mobile> saveMobile(@RequestBody Mobile mobile) {
        mobile.setId(null);
        Mobile saved = manager.saveMobile(mobile);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // The ID is supplied in the JSON body, matching the lecturer's curl example.
    @PutMapping("/mobile")
    public ResponseEntity<?> updateMobile(@RequestBody Mobile mobile) {
        if (mobile.getId() == null || !manager.exists(mobile.getId())) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Mobile not found"));
        }
        return ResponseEntity.ok(manager.saveMobile(mobile));
    }

    @DeleteMapping("/mobile/{id}")
    public ResponseEntity<?> deleteMobile(@PathVariable Long id) {
        if (!manager.exists(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Mobile not found"));
        }
        manager.deleteMobile(id);
        return ResponseEntity.ok(Map.of("message", "Mobile deleted"));
    }
}
