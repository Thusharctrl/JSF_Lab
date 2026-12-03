package com.example.demo;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookManager {
 @Autowired
 BookRepository repository;
    
 public List<Book> getAll() {
 return repository.findAll();
 }
    
 public Book get(Long id) {
 return repository.findById(id).orElse(null);
 }
    
 public void save(Book b) {
 repository.save(b);
 }
    
 public void delete(Long id) {
 repository.deleteById(id);
 }
}
