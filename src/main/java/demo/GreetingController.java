package demo;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingController {

    static final String MESSAGE = "Welcome to the portal";

    @GetMapping("/greeting")
    public Map<String, String> greeting() {
        return Map.of("message", MESSAGE);
    }
}