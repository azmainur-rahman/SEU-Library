package bd.edu.seu.library.controller;

import bd.edu.seu.library.service.BookService;
import bd.edu.seu.library.service.BorrowService;
import bd.edu.seu.library.service.StudentService;
import bd.edu.seu.library.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/borrows")
public class BorrowController {

    @Autowired private BorrowService borrowService;
    @Autowired private BookService bookService;
    @Autowired private StudentService studentService;
    @Autowired private TeacherService teacherService;


    @GetMapping
    public String viewBorrows(Model model) {
        model.addAttribute("transactions", borrowService.getAllTransactions());
        return "issue-list";
    }

    @GetMapping("/add")
    public String showIssueForm(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        model.addAttribute("students", studentService.getAllStudents());
        model.addAttribute("teachers", teacherService.getAllTeachers());
        return "issue-form";
    }


    @PostMapping("/save")
    public String saveIssue(@RequestParam("bookId") int bookId,
                            @RequestParam(value = "studentId", required = false) Integer studentId,
                            @RequestParam(value = "teacherId", required = false) Integer teacherId,
                            @RequestParam("dueDate") String dueDate) {

        borrowService.issueBook(bookId, studentId, teacherId, dueDate);
        return "redirect:/borrows";
    }

    @GetMapping("/return/{id}")
    public String returnBook(@PathVariable int id) {
        borrowService.returnBook(id);
        return "redirect:/borrows";
    }
}