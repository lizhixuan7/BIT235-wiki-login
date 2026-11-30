// Zhixuan Li | S1580666 | 
package edu.bit235.wiki.controller;

import edu.bit235.wiki.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

// Map requests to Thymeleaf views or redirects.
@Controller
public class LoginController {
    private static final String ADMIN_NAME = "adminName";
    private final AuthService authService;

    public LoginController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/")
    public String loginPage() {
        // Resolve templates/login.html.
        return "login";
    }

    @PostMapping("/login")
    public String signIn(@RequestParam(defaultValue = "") String username,
                         @RequestParam(defaultValue = "") String password,
                         HttpServletRequest request, Model model) {
        // Missing form fields arrive as empty strings. The service validates both.
        if (!authService.authenticate(username, password)) {
            model.addAttribute("message", "The username or password is incorrect.");
            return "login-error";
        }

        HttpSession session = request.getSession();
        // Rotate the session ID when authentication succeeds.
        request.changeSessionId();
        session.setAttribute(ADMIN_NAME, username);
        // The browser loads the next page with a GET after the POST.
        return "redirect:/welcome";
    }

    @GetMapping("/welcome")
    public String welcome(HttpServletRequest request, HttpServletResponse response, Model model) {
        // Look up the existing session without creating one for an anonymous visitor.
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute(ADMIN_NAME) == null) {
            return "redirect:/";
        }

        // Pass the session username to Thymeleaf and avoid caching this private page.
        response.setHeader("Cache-Control", "no-store");
        model.addAttribute("username", session.getAttribute(ADMIN_NAME));
        return "welcome";
    }

    @PostMapping("/logout")
    public String logout(HttpServletRequest request) {
        // Clear authentication and return to the sign-in form.
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        return "redirect:/";
    }
}
