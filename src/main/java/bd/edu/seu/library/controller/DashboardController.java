package bd.edu.seu.library.controller;

import bd.edu.seu.library.service.BookService;
import bd.edu.seu.library.service.CategoryService;
import bd.edu.seu.library.service.StudentService;
import bd.edu.seu.library.service.TeacherService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @Autowired private BookService bookService;
    @Autowired private StudentService studentService;
    @Autowired private TeacherService teacherService;

    @Autowired private CategoryService categoryService;

    @GetMapping("/")
    public String root() { return "redirect:/login"; }

    @GetMapping("/dashboard")
    public String showDashboard(Model model, HttpSession session) {

        if (session.getAttribute("adminName") == null) {
            return "redirect:/login";
        }


        model.addAttribute("adminName", session.getAttribute("adminName"));

        model.addAttribute("totalBooks", bookService.getTotalBooks());
        model.addAttribute("totalStudents", studentService.getTotalStudents());
        model.addAttribute("totalTeachers", teacherService.getTotalTeachers());
        model.addAttribute("totalCategories", categoryService.getTotalCategories());
        model.addAttribute("lowStockBooks", bookService.getLowStockBooks());

        return "dashboard";
    }
}