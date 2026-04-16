package org.example.ss09hw03.p2.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ThemeController {

    @PostMapping("/change-theme")
    public String changeTheme(@RequestParam("mode") String mode, HttpServletResponse response) {
        Cookie themeCookie = new Cookie("theme_mode", mode);
        themeCookie.setMaxAge(30 * 24 * 60 * 60);
        themeCookie.setHttpOnly(true);
        themeCookie.setSecure(true);
        themeCookie.setPath("/");
        response.addCookie(themeCookie);
        return "redirect:/";
    }

    @GetMapping("/")
    public String home(@CookieValue(value = "theme_mode", defaultValue = "light") String themeMode,
                       Model model) {
        model.addAttribute("theme", themeMode);
        return "home";
    }
}

