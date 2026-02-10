package com.question.QustionService.Helper;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Controller;

@Controller
public class MyDBHealthService implements HealthIndicator {
    private static final String DB_SERVICE = "Database service";

    public boolean isHealthGood(){
        //custom logic
        return true;
    }
    @Override
    public Health health() {
        if (isHealthGood()){
            return Health.up().withDetail(DB_SERVICE,"Database service is running").build();
        }
        return Health.down().withDetail(DB_SERVICE,"Database service is not running").build();
    }
}
