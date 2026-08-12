package com.anusha.scraper.config;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ScraperConfigTest {

    @Test
    void shouldCreateScraperConfig() {

        ScraperConfig config =
                new ScraperConfig(
                        "https://www.nasa.gov/images/",
                        20,
                        "downloaded-images",
                        4
                );

        assertEquals(
                "https://www.nasa.gov/images/",
                config.getUrl()
        );

        assertEquals(
                20,
                config.getMaxImages()
        );

        assertEquals(
                "downloaded-images",
                config.getOutputFolder()
        );

        assertEquals(
                4,
                config.getDownloaderCount()
        );
    }
}