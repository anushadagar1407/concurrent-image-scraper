package com.anusha.scraper.util;

import java.net.URI;

public class FileNameExtractor {

    private FileNameExtractor() {
    }

    public static String generateFileName(
            String imageUrl,
            int counter,
            String extension
    ) {

        try {

            String path =
                    URI.create(imageUrl)
                            .getPath();

            String originalName =
                    path.substring(
                            path.lastIndexOf("/") + 1
                    );

            // Remove everything after ?
            if (originalName.contains("?")) {

                originalName =
                        originalName.substring(
                                0,
                                originalName.indexOf("?")
                        );
            }

            // Empty filename fallback
            if (originalName.isBlank()) {

                return "image-"
                        + counter
                        + extension;
            }

            // Prevent ugly URL-style filenames
            if (originalName.startsWith("http")) {

                return "image-"
                        + counter
                        + extension;
            }

            // Keep only safe filename characters
            originalName =
                    originalName.replaceAll(
                            "[^a-zA-Z0-9._-]",
                            "_"
                    );

            return counter
                    + "-"
                    + originalName;

        } catch (Exception e) {

            return "image-"
                    + counter
                    + extension;
        }
    }
}