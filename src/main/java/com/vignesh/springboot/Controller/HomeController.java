package com.vignesh.springboot.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.vignesh.springboot.Entity.Employee;
import com.vignesh.springboot.Serivce.EmployeeSerive;

@Controller
public class HomeController {

    @Autowired
    private EmployeeSerive service;
    
    @GetMapping("/")
    public String home() {
        return "list";
    }

    // Show add form 
    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("employee", new Employee());
        return "add";
    }

    // Save employee
    @PostMapping("/save")
    public String saveEmployee(Employee employee) {
        service.saveEmp(employee);
        return "redirect:/list";
    }

    // List all employees
    @GetMapping("/list")
    public String getAllEmployees(Model model) {
        model.addAttribute("employees", service.fetchAll());
        return "list";
    }

    // View employee
    @GetMapping("/view/{id}")
    public String viewEmployee(@PathVariable long id, Model model) {
        model.addAttribute("employee", service.findById(id));
        return "view";
    }

    // Edit employee
    @GetMapping("/edit/{id}")
    public String editEmployee(@PathVariable long id, Model model) {
        model.addAttribute("employee", service.findById(id));
        return "edit";
    }

    // Update employee
    @PostMapping("/update")
    public String updateEmployee(Employee employee) {
        service.updateEmp(employee);
        return "redirect:/list";
    }

    // Delete employee
    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable long id) {
        service.delete(service.findById(id));
        return "redirect:/list";
    }
}