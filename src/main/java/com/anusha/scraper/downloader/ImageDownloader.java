package com.anusha.scraper.downloader;

import com.anusha.scraper.model.DownloadedImage;
import com.anusha.scraper.model.ImageToDownload;
import com.anusha.scraper.model.ScrapeReport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.concurrent.BlockingQueue;

public class ImageDownloader implements Runnable {

    private static final Logger log =
            LoggerFactory.getLogger(ImageDownloader.class);

    private static final int MAX_RETRIES = 3;

    private final BlockingQueue<ImageToDownload> downloadQueue;
    private final BlockingQueue<DownloadedImage> writeQueue;
    private final ScrapeReport scrapeReport;

    private final HttpClient client =
            HttpClient.newBuilder()
                    .connectTimeout(Duration.ofSeconds(15))
                    .followRedirects(HttpClient.Redirect.NORMAL)
                    .build();

    public ImageDownloader(
            BlockingQueue<ImageToDownload> downloadQueue,
            BlockingQueue<DownloadedImage> writeQueue,
            ScrapeReport scrapeReport) {

        this.downloadQueue = downloadQueue;
        this.writeQueue = writeQueue;
        this.scrapeReport = scrapeReport;
    }

    @Override
    public void run() {

        String threadName =
                Thread.currentThread().getName();

        log.info("[{}] Downloader task started.", threadName);

        try {

            while (true) {

                ImageToDownload imageToDownload =
                        downloadQueue.take();

                if (imageToDownload.poisonPill()) {

                    log.info("[{}] Shutdown signal received.", threadName);

                    writeQueue.put(
                            DownloadedImage.createPoisonPill()
                    );

                    break;
                }

                String pageUrl =
                        imageToDownload.pageUrl();

                String imageUrl =
                        imageToDownload.imageUrl();

                try {

                    log.info(
                            "[{}] Image to download (page: {}, link: {})",
                            threadName,
                            pageUrl,
                            imageUrl
                    );

                    byte[] bytes =
                            downloadImageWithRetries(
                                    imageUrl,
                                    threadName
                            );

                    writeQueue.put(
                            new DownloadedImage(
                                    imageUrl,
                                    bytes,
                                    findExtension(imageUrl),
                                    false
                            )
                    );

                    int succeeded =
                            scrapeReport.incrementDownloadsSucceeded();

                    int completed =
                            scrapeReport.getDownloadsCompleted();

                    log.info(
                            "[{}] Downloaded successfully: {}",
                            threadName,
                            imageUrl
                    );

                    log.info(
                            "Download progress: {}/{} completed, {} succeeded, {} failed",
                            completed,
                            scrapeReport.getImagesQueued(),
                            succeeded,
                            scrapeReport.getDownloadsFailed()
                    );

                } catch (Exception e) {

                    int failed =
                            scrapeReport.incrementDownloadsFailed();

                    int completed =
                            scrapeReport.getDownloadsCompleted();

                    log.warn(
                            "[{}] Failed after {} attempts: {}. Reason: {}",
                            threadName,
                            MAX_RETRIES,
                            imageUrl,
                            e.getMessage()
                    );

                    log.info(
                            "Download progress: {}/{} completed, {} succeeded, {} failed",
                            completed,
                            scrapeReport.getImagesQueued(),
                            scrapeReport.getDownloadsSucceeded(),
                            failed
                    );
                }
            }

        } catch (Exception e) {

            Thread.currentThread().interrupt();

            log.error(
                    "[{}] Downloader interrupted.",
                    threadName,
                    e
            );
        }

        log.info("[{}] Downloader task completed.", threadName);
    }

    private byte[] downloadImageWithRetries(
            String imageUrl,
            String threadName)
            throws Exception {

        Exception lastException =
                null;

        for (int attempt = 1;
             attempt <= MAX_RETRIES;
             attempt++) {

            try {

                log.info(
                        "[{}] Attempt {}/{} for {}",
                        threadName,
                        attempt,
                        MAX_RETRIES,
                        imageUrl
                );

                return downloadImage(imageUrl);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
                throw e;

            } catch (Exception e) {

                lastException = e;

                log.warn(
                        "[{}] Attempt {}/{} failed for {}. Reason: {}",
                        threadName,
                        attempt,
                        MAX_RETRIES,
                        imageUrl,
                        e.getMessage()
                );
            }
        }

        throw lastException;
    }

    private byte[] downloadImage(
            String imageUrl)
            throws IOException, InterruptedException {

        HttpRequest request =
                HttpRequest.newBuilder()
                        .uri(URI.create(imageUrl))
                        .timeout(Duration.ofSeconds(30))
                        .header("User-Agent", "Mozilla/5.0")
                        .GET()
                        .build();

        HttpResponse<byte[]> response =
                client.send(
                        request,
                        HttpResponse.BodyHandlers.ofByteArray()
                );

        if (response.statusCode() < 200
                || response.statusCode() >= 300) {

            throw new IOException(
                    "HTTP status code: "
                            + response.statusCode()
            );
        }

        return response.body();
    }

    private String findExtension(
            String imageUrl) {

        String clean =
                imageUrl.split("\\?")[0]
                        .toLowerCase();

        if (clean.endsWith(".png")) {
            return ".png";
        }

        if (clean.endsWith(".gif")) {
            return ".gif";
        }

        if (clean.endsWith(".webp")) {
            return ".webp";
        }

        if (clean.endsWith(".jpeg")) {
            return ".jpeg";
        }

        return ".jpg";
    }
}