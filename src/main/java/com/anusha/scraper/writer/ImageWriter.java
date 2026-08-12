package com.anusha.scraper.writer;

import com.anusha.scraper.model.DownloadedImage;
import com.anusha.scraper.model.ScrapeReport;
import com.anusha.scraper.util.FileNameExtractor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class ImageWriter implements Runnable {

    private static final Logger log =
            LoggerFactory.getLogger(ImageWriter.class);

    private final String outputFolder;

    private final BlockingQueue<DownloadedImage> writeQueue;

    private final ScrapeReport scrapeReport;

    private final AtomicInteger counter =
            new AtomicInteger(1);

    private final int downloaderCount;

    private int poisonPillsReceived = 0;

    public ImageWriter(
            String outputFolder,
            BlockingQueue<DownloadedImage> writeQueue,
            ScrapeReport scrapeReport,
            int downloaderCount) {

        this.outputFolder = outputFolder;
        this.writeQueue = writeQueue;
        this.scrapeReport = scrapeReport;
        this.downloaderCount = downloaderCount;
    }

    @Override
    public void run() {

        try {

            log.info("Writer started.");

            Path directory =
                    Path.of(outputFolder);

            Files.createDirectories(directory);

            while (true) {

                DownloadedImage image =
                        writeQueue.take();

                if (image.poisonPill()) {

                    poisonPillsReceived++;

                    log.info(
                            "Shutdown signal received ({}/{})",
                            poisonPillsReceived,
                            downloaderCount
                    );

                    if (poisonPillsReceived == downloaderCount) {

                        log.info("All shutdown signals received.");
                        break;
                    }

                    continue;
                }

                String fileName =
                        FileNameExtractor.generateFileName(
                                image.sourceUrl(),
                                counter.getAndIncrement(),
                                image.extension()
                        );

                log.info("Saving: {}", fileName);

                Files.write(
                        directory.resolve(fileName),
                        image.bytes()
                );

                MetadataWriter.write(
                        fileName,
                        image.sourceUrl(),
                        image.bytes().length
                );

                int written =
                        scrapeReport.incrementFilesWritten();

                log.info("Saved: {}", fileName);

                log.info(
                        "Write progress: {}/{} files written",
                        written,
                        scrapeReport.getDownloadsSucceeded()
                );
            }

            log.info("Writer completed.");

        } catch (Exception e) {

            log.error("Writer failed.", e);
        }
    }
}