package com.anusha.scraper.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FileNameExtractorTest {

    @Test
    void shouldGenerateFileNameFromImageUrl() {

        String result =
                FileNameExtractor.generateFileName(
                        "https://example.com/images/photo.png",
                        1,
                        ".png"
                );

        assertEquals(
                "1-photo.png",
                result
        );
    }

    @Test
    void shouldFallbackWhenUrlIsInvalid() {

        String result =
                FileNameExtractor.generateFileName(
                        "invalid url",
                        2,
                        ".jpg"
                );

        assertEquals(
                "image-2.jpg",
                result
        );
    }

    @Test
    void shouldFallbackWhenFileNameLooksLikeUrl() {

        String result =
                FileNameExtractor.generateFileName(
                        "https://example.com/images/https___mars_nasa_gov_photo.jpg",
                        3,
                        ".jpg"
                );

        assertEquals(
                "image-3.jpg",
                result
        );
    }
}