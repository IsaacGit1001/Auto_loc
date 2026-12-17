
package fr.ece.autoloc.web.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SecurityController {

    @GetMapping("/api/public/ping")
    public String publicPing() {
        return "Public API is working!";
    }

    @GetMapping("/api/hello")
    public String hello() {
        return "Hello! You are authenticated.";
    }

    @GetMapping("/api/admin/report")
    public String adminReport() {
        return "Admin report accessed successfully.";
    }
}
