package bd.edu.seu.library.controller;

import bd.edu.seu.library.dto.VendorDTO;
import bd.edu.seu.library.service.VendorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/vendors")
public class VendorController {

    @Autowired
    private VendorService vendorService;

    @PostMapping("/add")
    public String addVendor(@ModelAttribute("newVendor") VendorDTO vendorDTO) {
        vendorService.saveVendor(vendorDTO);
        return "redirect:/categories";
    }

    @GetMapping("/delete/{id}")
    public String deleteVendor(@PathVariable int id) {
        vendorService.deleteVendor(id);
        return "redirect:/categories";
    }
}