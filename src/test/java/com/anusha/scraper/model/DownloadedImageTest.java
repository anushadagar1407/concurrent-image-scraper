package com.anusha.scraper.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DownloadedImageTest {

    @Test
    void shouldCreateDownloadedImage() {

        byte[] bytes =
                new byte[]{1, 2, 3};

        DownloadedImage image =
                new DownloadedImage(
                        "https://example.com/image.jpg",
                        bytes,
                        ".jpg",
                        false
                );

        assertEquals(
                "https://example.com/image.jpg",
                image.sourceUrl()
        );

        assertEquals(
                ".jpg",
                image.extension()
        );

        assertEquals(
                3,
                image.bytes().length
        );
    }

    @Test
    void shouldCreatePoisonPill() {

        DownloadedImage image =
                DownloadedImage.createPoisonPill();

        assertTrue(
                image.poisonPill()
        );
    }
}