package com.example.demo;

import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.*;
import org.springframework.ui.*;
import org.springframework.web.bind.annotation.*;

@Controller
public class BookController {
    @Autowired
    BookRepository repo;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("books", repo.findAll());
        return "index";
    }

    @GetMapping("/new")
    public String addForm(Model model) {
        model.addAttribute("book", new Book());
        return "book_form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Book book = repo.findById(id).orElse(null);
        if (book == null) return "redirect:/";
        model.addAttribute("book", book);
        return "book_form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Book book) {
        repo.save(book);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        if (repo.existsById(id)) repo.deleteById(id);
        return "redirect:/";
    }
}
