package com.anusha.scraper.scraper;

import com.anusha.scraper.model.ImageToDownload;
import com.anusha.scraper.model.ScrapeReport;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.URL;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.BlockingQueue;

public class ImageScraper implements Runnable {

    private static final Logger log =
            LoggerFactory.getLogger(ImageScraper.class);

    private final String sourceUrl;
    private final int maxImages;
    private final BlockingQueue<ImageToDownload> downloadQueue;
    private final ScrapeReport scrapeReport;
    private final int downloaderCount;

    public ImageScraper(
            String sourceUrl,
            int maxImages,
            BlockingQueue<ImageToDownload> downloadQueue,
            ScrapeReport scrapeReport,
            int downloaderCount) {

        this.sourceUrl = sourceUrl;
        this.maxImages = maxImages;
        this.downloadQueue = downloadQueue;
        this.scrapeReport = scrapeReport;
        this.downloaderCount = downloaderCount;
    }

    @Override
    public void run() {

        try {

            log.info("Starting scraper...");
            log.info("Fetching page: {}", sourceUrl);

            Document document =
                    Jsoup.connect(sourceUrl)
                            .userAgent("Mozilla/5.0")
                            .timeout(20000)
                            .get();

            log.info("Page fetched successfully.");

            Elements imageElements =
                    document.select("img[src],img[data-src],source[srcset]");

            log.info("Image elements found: {}", imageElements.size());

            Set<String> uniqueUrls =
                    new LinkedHashSet<>();

            for (Element image : imageElements) {

                addIfValid(
                        uniqueUrls,
                        image.attr("abs:src")
                );

                addIfValid(
                        uniqueUrls,
                        image.attr("abs:data-src")
                );

                String srcSet =
                        image.attr("srcset");

                if (!srcSet.isBlank()) {

                    String firstImage =
                            extractFirstUrlFromSrcSet(
                                    srcSet,
                                    sourceUrl
                            );

                    addIfValid(
                            uniqueUrls,
                            firstImage
                    );
                }
            }

            scrapeReport.setImagesDiscovered(
                    uniqueUrls.size()
            );

            log.info(
                    "Unique valid image URLs found: {}",
                    uniqueUrls.size()
            );

            int count = 0;

            for (String imageUrl : uniqueUrls) {

                if (count >= maxImages) {
                    break;
                }

                ImageToDownload imageToDownload =
                        new ImageToDownload(
                                sourceUrl,
                                imageUrl,
                                false
                        );

                downloadQueue.put(imageToDownload);

                count++;

                int queued =
                        scrapeReport.incrementImagesQueued();

                log.info(
                        "Image added to download queue ({}/{}): {}",
                        queued,
                        maxImages,
                        imageUrl
                );
            }

            log.info(
                    "Total images added to queue: {}",
                    count
            );

        } catch (Exception e) {

            log.error("Scraper failed.", e);

        } finally {

            try {

                log.info("Sending shutdown signals to downloaders...");

                for (int i = 0; i < downloaderCount; i++) {

                    downloadQueue.put(
                            ImageToDownload.createPoisonPill()
                    );
                }

                log.info("Shutdown signals sent.");

            } catch (Exception e) {

                log.error("Failed to send shutdown signals.", e);
            }

            log.info("Scraper completed.");
        }
    }

    private void addIfValid(
            Set<String> imageUrls,
            String imageUrl) {

        if (imageUrl == null || imageUrl.isBlank()) {
            return;
        }

        String lower =
                imageUrl.toLowerCase();

        boolean validHttp =
                lower.startsWith("http://")
                        || lower.startsWith("https://");

        boolean image =
                lower.contains(".jpg")
                        || lower.contains(".jpeg")
                        || lower.contains(".png")
                        || lower.contains(".webp")
                        || lower.contains(".gif");

        if (validHttp && image) {
            imageUrls.add(imageUrl);
        }
    }

    private String extractFirstUrlFromSrcSet(
            String srcSet,
            String baseUrl) {

        try {

            String firstCandidate =
                    srcSet.split(",")[0].trim();

            String firstUrl =
                    firstCandidate.split("\\s+")[0];

            return new URL(
                    new URL(baseUrl),
                    firstUrl
            ).toString();

        } catch (Exception e) {

            return "";
        }
    }
}