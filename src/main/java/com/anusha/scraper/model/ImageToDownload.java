package com.anusha.scraper.model;

public record ImageToDownload(
        String pageUrl,
        String imageUrl,
        boolean poisonPill
) {

    public static ImageToDownload createPoisonPill() {
        return new ImageToDownload("", "", true);
    }
}