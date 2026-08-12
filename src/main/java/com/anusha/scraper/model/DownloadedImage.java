package com.anusha.scraper.model;

public record DownloadedImage(
        String sourceUrl,
        byte[] bytes,
        String extension,
        boolean poisonPill
) {

    public static DownloadedImage createPoisonPill() {
        return new DownloadedImage("", new byte[0], "", true);
    }
}