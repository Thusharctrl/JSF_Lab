package com.example.demo;

import org.springframework.data.jpa.repository.*;

public interface BookRepository extends JpaRepository<Book, Long> {}
