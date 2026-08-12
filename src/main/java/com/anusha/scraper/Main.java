package com.anusha.scraper;

import com.anusha.scraper.config.ScraperConfig;
import com.anusha.scraper.pipeline.ImageScraperPipeline;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {

    private static final Logger log =
            LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {

        logHeaderAndJavaVersion();

        String url =
                args.length > 0
                        ? args[0]
                        : "https://www.nasa.gov/images/";

        int maxImages =
                args.length > 1
                        ? Integer.parseInt(args[1])
                        : 20;

        String outputFolder =
                args.length > 2
                        ? args[2]
                        : "downloaded-images";

        int downloaderCount =
                args.length > 3
                        ? Integer.parseInt(args[3])
                        : 4;

        if (downloaderCount <= 0) {
            throw new IllegalArgumentException(
                    "Downloader count must be greater than zero."
            );
        }

        log.info("Application configuration loaded.");
        log.info("URL: {}", url);
        log.info("Max images: {}", maxImages);
        log.info("Output folder: {}", outputFolder);
        log.info("Downloader count: {}", downloaderCount);

        ScraperConfig config =
                new ScraperConfig(
                        url,
                        maxImages,
                        outputFolder,
                        downloaderCount
                );

        ImageScraperPipeline pipeline =
                new ImageScraperPipeline(config);

        pipeline.start();
    }

    private static void logHeaderAndJavaVersion() {

        log.info("====================================");
        log.info("Concurrent Image Scraper");
        log.info("Java version: {}", System.getProperty("java.version"));
        log.info("====================================");
    }
}