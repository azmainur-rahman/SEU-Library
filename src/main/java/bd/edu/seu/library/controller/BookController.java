package bd.edu.seu.library.controller;

import bd.edu.seu.library.dto.BookDTO;
import bd.edu.seu.library.service.BookService;
import bd.edu.seu.library.service.CategoryService;
import bd.edu.seu.library.service.VendorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/books")
public class BookController {

    @Autowired private BookService bookService;
    @Autowired private CategoryService categoryService;
    @Autowired private VendorService vendorService;

    @GetMapping("")
    public String getAllBooks(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        return "books";
    }

    @GetMapping("/search")
    public String searchBooks(@RequestParam("q") String keyword, Model model) {
        model.addAttribute("books", bookService.searchBooks(keyword));
        return "books";
    }

    @GetMapping("/add")
    public String showAddBookForm(Model model) {
        model.addAttribute("book", new BookDTO());
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("vendors", vendorService.getAllVendors());
        model.addAttribute("action", "add");
        return "book-form";
    }

    @PostMapping("/save")
    public String saveBook(@ModelAttribute BookDTO bookDTO) {
        bookService.saveBook(bookDTO);
        return "redirect:/books";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        model.addAttribute("book", bookService.getBookById(id));
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("vendors", vendorService.getAllVendors());
        model.addAttribute("action", "edit");
        return "book-form";
    }

    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable int id) {
        bookService.deleteBook(id);
        return "redirect:/books";
    }
}