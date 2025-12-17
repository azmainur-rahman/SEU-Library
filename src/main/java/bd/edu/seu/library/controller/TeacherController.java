package bd.edu.seu.library.controller;

import bd.edu.seu.library.dto.TeacherDTO;
import bd.edu.seu.library.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/teachers")
public class TeacherController {

    @Autowired
    private TeacherService teacherService;

    @GetMapping
    public String viewTeachers(Model model) {
        model.addAttribute("teachers", teacherService.getAllTeachers());
        return "teachers";
    }

    @GetMapping("/search")
    public String searchTeachers(@RequestParam("q") String keyword, Model model) {
        model.addAttribute("teachers", teacherService.searchTeachers(keyword));
        model.addAttribute("searchQuery", keyword);
        return "teachers";
    }

    @GetMapping("/add")
    public String showAddTeacherForm(Model model) {
        model.addAttribute("teacher", new TeacherDTO());
        model.addAttribute("action", "add");
        return "teacher-form";
    }


    @PostMapping("/save")
    public String saveTeacher(@ModelAttribute TeacherDTO teacherDTO) {
        teacherService.saveTeacher(teacherDTO);
        return "redirect:/teachers";
    }

    @GetMapping("/edit/{id}")
    public String showEditTeacherForm(@PathVariable int id, Model model) {
        TeacherDTO teacher = teacherService.getTeacherById(id);
        model.addAttribute("teacher", teacher);
        model.addAttribute("action", "edit");
        return "teacher-form";
    }

    @GetMapping("/delete/{id}")
    public String deleteTeacher(@PathVariable int id) {
        teacherService.deleteTeacher(id);
        return "redirect:/teachers";
    }
}