package com.example.demo;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookManager {

    @Autowired
    BookRepository repo;

    public List<Book> getAll() {
        return repo.findAll();
    }

    public Book get(Long id) {
        return repo.findById(id).get();
    }

    public void save(Book b) {
        repo.save(b);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
