package bd.edu.seu.library.controller;

import bd.edu.seu.library.dto.StudentDTO;
import bd.edu.seu.library.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;


    @GetMapping
    public String viewStudents(Model model) {
        model.addAttribute("students", studentService.getAllStudents());
        return "students";
    }


    @GetMapping("/search")
    public String searchStudents(@RequestParam("q") String keyword, Model model) {
        model.addAttribute("students", studentService.searchStudents(keyword));
        return "students";
    }


    @GetMapping("/add")
    public String showAddStudentForm(Model model) {
        model.addAttribute("student", new StudentDTO());
        model.addAttribute("action", "add");
        return "student-form";
    }


    @PostMapping("/save")
    public String saveStudent(@ModelAttribute StudentDTO studentDTO) {
        studentService.saveStudent(studentDTO);
        return "redirect:/students";
    }


    @GetMapping("/edit/{id}")
    public String showEditStudentForm(@PathVariable int id, Model model) {
        model.addAttribute("student", studentService.getStudentById(id));
        model.addAttribute("action", "edit");
        return "student-form";
    }


    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable int id) {
        studentService.deleteStudent(id);
        return "redirect:/students";
    }
}