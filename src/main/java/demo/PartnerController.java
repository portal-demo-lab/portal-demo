package demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// Endpoints used only when this artifact runs as the synthetic partner service.
@RestController
public class PartnerController {

    @Value("${PARTNER_DELAY_MS:40000}")
    private long delayMs;

    @GetMapping("/export")
    public String export() throws InterruptedException {
        Thread.sleep(delayMs);
        return "export-ok";
    }

    @GetMapping("/work")
    public String work(@RequestParam(defaultValue = "60000") long ms,
                       @RequestParam(defaultValue = "0.6") double duty) throws InterruptedException {
        long end = System.currentTimeMillis() + ms;
        double load = Math.max(0.0, Math.min(1.0, duty));
        long busyMs = Math.round(100 * load);
        long x = 0;
        while (System.currentTimeMillis() < end) {
            long sliceEnd = System.currentTimeMillis() + busyMs;
            while (System.currentTimeMillis() < sliceEnd) {
                x += System.nanoTime() % 7;
            }
            Thread.sleep(100 - busyMs);
        }
        return "work-done " + (x % 10);
    }
}
