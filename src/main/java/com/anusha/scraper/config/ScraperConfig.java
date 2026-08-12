package com.anusha.scraper.config;

public class ScraperConfig {

    private final String url;
    private final int maxImages;
    private final String outputFolder;
    private final int downloaderCount;

    public ScraperConfig(
            String url,
            int maxImages,
            String outputFolder,
            int downloaderCount) {

        this.url = url;
        this.maxImages = maxImages;
        this.outputFolder = outputFolder;
        this.downloaderCount = downloaderCount;
    }

    public String getUrl() {
        return url;
    }

    public int getMaxImages() {
        return maxImages;
    }

    public String getOutputFolder() {
        return outputFolder;
    }

    public int getDownloaderCount() {
        return downloaderCount;
    }
}