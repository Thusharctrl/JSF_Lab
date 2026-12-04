package com.example.demo;

import java.util.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.*;
import org.springframework.stereotype.*;

@Controller
public class AppController {
    @Autowired
    BookManager manager;

    @GetMapping("/")
    public String getAll(Model model) {
        model.addAttribute("booklist", manager.getAll());
        return "index";
    }

    @GetMapping("/new")
    public String addBook() {
        return "create_book_form";
    }

    @GetMapping("/edit/{id}")
    public String editBook(@PathVariable Long id, Model model) {
        model.addAttribute("book", manager.get(id));
        return "edit_form";
    }

    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        manager.delete(id);
        return "redirect:/";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Book b) {
        manager.save(b);
        return "redirect:/";
    }
}
