package demo;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingController {

    static final String MESSAGE = "ポータルへようこそ";

    @GetMapping("/greeting")
    public Map<String, String> greeting() {
        return Map.of("message", MESSAGE);
    }
}
