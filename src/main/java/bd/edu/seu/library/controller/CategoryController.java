package bd.edu.seu.library.controller;

import bd.edu.seu.library.dto.CategoryDTO;
import bd.edu.seu.library.dto.VendorDTO;
import bd.edu.seu.library.service.CategoryService;
import bd.edu.seu.library.service.VendorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categories")
public class CategoryController {

    @Autowired private CategoryService categoryService;
    @Autowired private VendorService vendorService;

    @GetMapping
    public String viewCategoriesAndVendors(Model model) {
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("vendors", vendorService.getAllVendors());
        model.addAttribute("newCategory", new CategoryDTO());
        model.addAttribute("newVendor", new VendorDTO());

        return "categories";
    }

    @PostMapping("/add")
    public String addCategory(@ModelAttribute("newCategory") CategoryDTO categoryDTO) {
        categoryService.saveCategory(categoryDTO);
        return "redirect:/categories";
    }

    @GetMapping("/delete/{id}")
    public String deleteCategory(@PathVariable int id) {
        categoryService.deleteCategory(id);
        return "redirect:/categories";
    }
}