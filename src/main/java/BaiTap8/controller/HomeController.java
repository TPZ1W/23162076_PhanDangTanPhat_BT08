package BaiTap8.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    
    @GetMapping("/")
    public String index() {
        // Redirect to admin home page
        return "redirect:/admin/home";
    }
    
    @GetMapping("/admin")
    public String adminHome() {
        return "redirect:/admin/home";
    }
    
    @GetMapping("/admin/home")
    public String showAdminHome() {
        return "admin/home";
    }
}
