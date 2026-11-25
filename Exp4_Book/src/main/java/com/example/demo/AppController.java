package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AppController {

    @Autowired
    private BookManager manager;

    @GetMapping("/")
    public String showHomePage(Model model) {
        model.addAttribute("booklist", manager.getAllBooks());
        return "index";
    }

    @GetMapping("/new")
    public String showCreatePage(Model model) {
        model.addAttribute("book", new Book());
        return "create_book_form";
    }

    @PostMapping("/save")
    public String saveBook(@ModelAttribute Book book) {
        manager.saveBook(book);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editBook(@PathVariable Long id, Model model) {
        Book book = manager.getBookById(id);
        if (book == null) {
            return "redirect:/";
        }
        model.addAttribute("book", book);
        return "edit_form";
    }

    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        if (manager.getBookById(id) != null) {
            manager.deleteBook(id);
        }
        return "redirect:/";
    }
}
