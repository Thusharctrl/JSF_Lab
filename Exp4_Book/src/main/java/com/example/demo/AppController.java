package com.example.demo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AppController {
 @Autowired
 BookManager manager;
    
 @GetMapping("/")
 public String home(Model m) {
 m.addAttribute("booklist", manager.getAll());
 return "index";
 }
    
 @GetMapping("/new")
 public String create() {
 return "create_book_form";
 }
    
 @PostMapping("/save")
 public String save(@ModelAttribute Book b) {
 manager.save(b);
 return "redirect:/";
 }
    
 @GetMapping("/edit/{id}")
 public String edit(@PathVariable Long id, Model m) {
 Book b = manager.get(id);
 if (b == null) return "redirect:/";
 m.addAttribute("book", b);
 return "edit_form";
 }
    
 @GetMapping("/delete/{id}")
 public String delete(@PathVariable Long id) {
 if (manager.get(id) != null) manager.delete(id);
 return "redirect:/";
 }
    
}
