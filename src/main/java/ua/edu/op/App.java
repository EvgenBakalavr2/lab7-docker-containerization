package ua.edu.op;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.Map;

@SpringBootApplication
@RestController
@RequestMapping("/api")
public class App {
    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }

    @GetMapping("/status")
    public Map<String, Object> status() {
        return Map.of(
            "service", "Containerized Security Web App",
            "status", "RUNNING",
            "timestamp", Instant.now().toString()
        );
    }

    @PostMapping("/echo")
    public Map<String, Object> echo(@RequestBody Map<String, Object> payload) {
        return Map.of(
            "received", payload,
            "processed", true
        );
    }
}
