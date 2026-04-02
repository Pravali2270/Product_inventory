package com.pravallika.inventory.schedular;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.CacheManager;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class CacheSchedular {
    /*Scheduler — Automatic Cache Clear
    Scheduler clears all caches periodically (example: every midnight)
     */

    private final CacheManager cacheManager;

    //runs every night at 2AM
    @Scheduled(cron="0 0 2 * * ?")
    public void clearAllCaches(){
        log.warn("Scheduled task: Clearing all caches ......");
        cacheManager.getCacheNames()
                .forEach(names->{
                    log.info("Clearing cache",names);
                    cacheManager.getCache(names).clear();
                });
        log.info("All caches cleared.");

    }

}

