package demo;

import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VersionController {

    @Value("${app.release:local}")
    private String release;

    @Value("${app.commit:unknown}")
    private String commit;

    @Value("${app.environment:local}")
    private String environment;

    @GetMapping("/version")
    public Map<String, String> version() {
        return Map.of("release", release, "commit", commit, "environment", environment);
    }
}