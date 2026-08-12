package com.anusha.scraper.pipeline;

import com.anusha.scraper.config.ScraperConfig;
import com.anusha.scraper.downloader.ImageDownloader;
import com.anusha.scraper.model.DownloadedImage;
import com.anusha.scraper.model.ImageToDownload;
import com.anusha.scraper.model.ScrapeReport;
import com.anusha.scraper.scraper.ImageScraper;
import com.anusha.scraper.writer.ImageWriter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;

public class ImageScraperPipeline {

    private static final Logger log =
            LoggerFactory.getLogger(ImageScraperPipeline.class);

    private final ScraperConfig config;

    public ImageScraperPipeline(
            ScraperConfig config) {

        this.config = config;
    }

    public void start() {

        int downloaderCount =
                config.getDownloaderCount();

        ExecutorService downloaderExecutor =
                Executors.newFixedThreadPool(downloaderCount);

        ScrapeReport scrapeReport =
                new ScrapeReport();

        try {

            log.info("Starting pipeline...");
            log.info("Source URL: {}", config.getUrl());
            log.info("Max images: {}", config.getMaxImages());
            log.info("Output folder: {}", config.getOutputFolder());
            log.info("Downloader executor threads: {}", downloaderCount);

            BlockingQueue<ImageToDownload> downloadQueue =
                    new LinkedBlockingQueue<>();

            BlockingQueue<DownloadedImage> writeQueue =
                    new LinkedBlockingQueue<>();

            Thread scraper =
                    new Thread(
                            new ImageScraper(
                                    config.getUrl(),
                                    config.getMaxImages(),
                                    downloadQueue,
                                    scrapeReport,
                                    downloaderCount
                            ),
                            "Scraper"
                    );

            Thread writer =
                    new Thread(
                            new ImageWriter(
                                    config.getOutputFolder(),
                                    writeQueue,
                                    scrapeReport,
                                    downloaderCount
                            ),
                            "Writer"
                    );

            log.info("Starting writer thread...");
            writer.start();

            log.info("Submitting downloader tasks to executor...");

            List<Future<?>> downloaderTasks =
                    new ArrayList<>();

            for (int i = 0; i < downloaderCount; i++) {

                Future<?> task =
                        downloaderExecutor.submit(
                                new ImageDownloader(
                                        downloadQueue,
                                        writeQueue,
                                        scrapeReport
                                )
                        );

                downloaderTasks.add(task);

                log.info("Submitted downloader task {}", i + 1);
            }

            log.info("Starting scraper thread...");
            scraper.start();

            log.info("Waiting for scraper to complete...");
            scraper.join();
            log.info("Scraper completed.");

            log.info("Waiting for downloader executor tasks to complete...");

            for (Future<?> task : downloaderTasks) {
                task.get();
            }

            log.info("All downloader tasks completed.");

            log.info("Waiting for writer to complete...");
            writer.join();

            scrapeReport.markFinished();

            log.info("Writer completed.");
            log.info("Pipeline completed successfully.");
            log.info(scrapeReport.summary());

        } catch (Exception e) {

            scrapeReport.markFinished();

            log.error("Pipeline failed.", e);
            log.info(scrapeReport.summary());

        } finally {

            downloaderExecutor.shutdown();
            log.info("Downloader executor shutdown.");
        }
    }
}