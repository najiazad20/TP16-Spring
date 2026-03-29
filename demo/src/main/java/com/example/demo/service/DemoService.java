package com.example.demo.service;


import io.micrometer.core.instrument.MeterRegistry;
import org.slf4j.Logger;

import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class DemoService {

    private static final Logger logger = LoggerFactory.getLogger(DemoService.class);

    private final MeterRegistry meterRegistry;

    public DemoService(MeterRegistry meterRegistry) {
        this.meterRegistry = meterRegistry;
    }

    public String processData() {
        logger.info("Démarrage du traitement des données");
        meterRegistry.counter("custom.requests.count").increment();

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            logger.error("Erreur dans le traitement", e);
            Thread.currentThread().interrupt();
        }

        logger.info("Traitement terminé avec succès");
        return "Traitement effectué";
    }
}