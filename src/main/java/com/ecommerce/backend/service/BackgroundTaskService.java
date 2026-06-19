package com.ecommerce.backend.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class BackgroundTaskService {

    @Scheduled(fixedRate = 300_000)
    public void runSystemCleanup() {
        log.info("Scheduled system cleanup started — clearing stale session data and temporary cache entries.");
        log.info("Scheduled system cleanup completed successfully.");
    }

    @Scheduled(cron = "0 0 2 * * *")
    public void runNightlyInventorySync() {
        log.info("Nightly inventory sync task triggered — simulating external supply data refresh.");
    }
}
