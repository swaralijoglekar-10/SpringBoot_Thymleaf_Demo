package com.example.thymleaf_studentenrollmenttracker;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

// The @RestController annotation is used for REST APIs and returns data (like JSON) directly, 
// not views (like HTML templates). 
@Controller //this can serve templates
public class StudentController {

    // In-memory list to simulate a database
    private final List<Student> studentList = new ArrayList<>();
    private final AtomicLong studentIdCounter = new AtomicLong(1);

    public StudentController() {
        // Initial mock data
        studentList.add(new Student(studentIdCounter.getAndIncrement(), "Alice", "Smith", LocalDate.of(2023, 9, 1), 11, true));
        studentList.add(new Student(studentIdCounter.getAndIncrement(), "Bob", "Johnson", LocalDate.of(2022, 9, 1), 12, true));
    }
    
    @GetMapping("/")
    public String showStudentList(Model model){
        //Model is an Interface in the spring core package under com.springframework.ui is 
        // used for transferring the data or attributes from our business logic to the rendering view pages.
        model.addAttribute("students", studentList);
        return "list";
    }
    
    //Shows the form to add a new Student
    @GetMapping("/add")
    public String showAddForm(Model model){
        model.addAttribute("newStudent", new Student());
        return "form";
    }
    
    @PostMapping("/add")
    public String addNewStudent(@ModelAttribute Student newStudent, RedirectAttributes redirectAttributes){
        newStudent.setId(studentIdCounter.getAndIncrement());
        newStudent.setEnrollmentDate(LocalDate.now());
        studentList.add(newStudent);

        redirectAttributes.addFlashAttribute("message",
                "Successfully enrolled " + newStudent.getFirstName() + "!");
        return "redirect:/";
    }
    
}
