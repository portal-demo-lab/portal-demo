package demo;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

import javax.sql.DataSource;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CatalogController {

    private final ObjectProvider<DataSource> dataSource;

    @Value("${demo.version}")
    private String version;

    @Value("${demo.failure-rate}")
    private double failureRate;

    @Value("${demo.normal-seconds}")
    private double normalSeconds;

    @Value("${demo.slow-seconds}")
    private double slowSeconds;

    @Value("${demo.query-timeout-seconds}")
    private int queryTimeoutSeconds;

    public CatalogController(ObjectProvider<DataSource> dataSource) {
        this.dataSource = dataSource;
    }

    @GetMapping("/catalog")
    public Map<String, Object> catalog() {
        DataSource ds = dataSource.getIfAvailable();
        if (ds == null) {
            throw new IllegalStateException("catalog database is not configured");
        }
        JdbcTemplate jdbc = new JdbcTemplate(ds);
        jdbc.setQueryTimeout(queryTimeoutSeconds);

        boolean slow = ThreadLocalRandom.current().nextDouble() < failureRate;
        double seconds = slow ? slowSeconds : normalSeconds;
        // SLEEP stands in for a slow catalog query; a query timeout surfaces as a failed DB dependency.
        jdbc.queryForObject("SELECT SLEEP(?)", Integer.class, seconds);

        return Map.of(
                "version", version,
                "items", List.of(
                        Map.of("id", "A-100", "name", "Sample item A"),
                        Map.of("id", "B-200", "name", "Sample item B")));
    }
}
