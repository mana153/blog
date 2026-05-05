package com.example.blog;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import java.util.List;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // HOME (like "/")
    @GetMapping("")
    public String home(Model model) {
        List<Student> students = studentRepository.findAll();
        model.addAttribute("students", students);
        return "student-home";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("student", new Student());

        model.addAttribute("formAction", "/students/create");
        model.addAttribute("formTitle", "Create Student");
        model.addAttribute("submitLabel", "Add Student");

        return "student-create";
    }

    // SAVE
    @PostMapping("/create")
    public String create(Student student) {
        studentRepository.save(student);
        return "redirect:/students";
    }

    // VIEW ONE (optional but good for marks)
    @GetMapping("/view/{id}")
    public String view(@PathVariable Long id, Model model) {
        Student s = studentRepository.findById(id).orElse(null);
        if (s == null) return "redirect:/students";

        model.addAttribute("student", s);
        return "student-view";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Student s = studentRepository.findById(id).orElse(null);
        if (s == null) return "redirect:/students";

        model.addAttribute("student", s);

        model.addAttribute("formAction", "/students/edit/" + id);
        model.addAttribute("formTitle", "Edit Student");
        model.addAttribute("submitLabel", "Update Student");

        return "student-create";
    }

    // UPDATE
    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id, Student form) {
        Student s = studentRepository.findById(id).orElse(null);

        if (s != null) {
            s.setName(form.getName());
            s.setEmail(form.getEmail());
            s.setCourse(form.getCourse());
            s.setAge(form.getAge());
            s.setCgpa(form.getCgpa());
            s.setPhone(form.getPhone());
            s.setGender(form.getGender());
            s.setActive(form.getActive());

            studentRepository.save(s);
        }

        return "redirect:/students";
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        studentRepository.deleteById(id);
        return "redirect:/students";
    }
}