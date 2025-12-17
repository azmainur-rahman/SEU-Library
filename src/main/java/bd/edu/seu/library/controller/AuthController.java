package bd.edu.seu.library.controller;

import bd.edu.seu.library.model.Admin;
import bd.edu.seu.library.service.AdminService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    @Autowired
    private AdminService adminService;

    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String processLogin(@RequestParam String username, @RequestParam String password, HttpSession session) {
        Admin admin = adminService.verifyLogin(username, password);

        if (admin != null) {
            session.setAttribute("adminId", admin.getId());
            session.setAttribute("adminName", admin.getFullName());
            return "redirect:/dashboard";
        } else {
            return "redirect:/login?error=invalid";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login?success=logout";
    }
}