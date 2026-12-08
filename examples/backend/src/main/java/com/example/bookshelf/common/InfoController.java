package com.example.bookshelf.common;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InfoController {

    public record Info(String applicationName, String version, List<String> studentIds) {
    }

    @GetMapping("/api/info")
    public Info info() {
        return new Info("Bookshelf", "1.0.0", List.of("79731", "79879"));
    }
}
