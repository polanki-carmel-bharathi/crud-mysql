package com.example.crud.controller;
import com.example.crud.entity.Employee;
import com.example.crud.repository.EmployeeRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller
public class EmployeeController {
 private final EmployeeRepository repo;
 public EmployeeController(EmployeeRepository repo){this.repo=repo;}
 @GetMapping("/") public String index(Model model){ model.addAttribute("employees", repo.findAll()); model.addAttribute("employee", new Employee()); return "index"; }
 @PostMapping("/save") public String save(@ModelAttribute Employee employee){ repo.save(employee); return "redirect:/"; }
 @GetMapping("/delete/{id}") public String delete(@PathVariable Long id){ repo.deleteById(id); return "redirect:/"; }
 @GetMapping("/edit/{id}") public String edit(@PathVariable Long id, Model model){ model.addAttribute("employees", repo.findAll()); model.addAttribute("employee", repo.findById(id).orElse(new Employee())); return "index"; }
}