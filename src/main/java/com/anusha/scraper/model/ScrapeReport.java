package com.anusha.scraper.model;

import java.util.concurrent.atomic.AtomicInteger;

public class ScrapeReport {

    private final long startedAtMillis =
            System.currentTimeMillis();

    private volatile long finishedAtMillis;

    private final AtomicInteger imagesDiscovered =
            new AtomicInteger(0);

    private final AtomicInteger imagesQueued =
            new AtomicInteger(0);

    private final AtomicInteger downloadsSucceeded =
            new AtomicInteger(0);

    private final AtomicInteger downloadsFailed =
            new AtomicInteger(0);

    private final AtomicInteger filesWritten =
            new AtomicInteger(0);

    public void setImagesDiscovered(int count) {
        imagesDiscovered.set(count);
    }

    public int incrementImagesQueued() {
        return imagesQueued.incrementAndGet();
    }

    public int incrementDownloadsSucceeded() {
        return downloadsSucceeded.incrementAndGet();
    }

    public int incrementDownloadsFailed() {
        return downloadsFailed.incrementAndGet();
    }

    public int incrementFilesWritten() {
        return filesWritten.incrementAndGet();
    }

    public int getImagesDiscovered() {
        return imagesDiscovered.get();
    }

    public int getImagesQueued() {
        return imagesQueued.get();
    }

    public int getDownloadsSucceeded() {
        return downloadsSucceeded.get();
    }

    public int getDownloadsFailed() {
        return downloadsFailed.get();
    }

    public int getFilesWritten() {
        return filesWritten.get();
    }

    public int getDownloadsCompleted() {
        return downloadsSucceeded.get()
                + downloadsFailed.get();
    }

    public void markFinished() {
        finishedAtMillis =
                System.currentTimeMillis();
    }

    public long getDurationMillis() {

        long end =
                finishedAtMillis == 0
                        ? System.currentTimeMillis()
                        : finishedAtMillis;

        return end - startedAtMillis;
    }

    public String summary() {

        return """
                
                =========================
                SCRAPE REPORT
                =========================
                Images discovered : %d
                Images queued     : %d
                Downloads success : %d
                Downloads failed  : %d
                Files written     : %d
                Duration          : %d ms
                =========================
                """.formatted(
                getImagesDiscovered(),
                getImagesQueued(),
                getDownloadsSucceeded(),
                getDownloadsFailed(),
                getFilesWritten(),
                getDurationMillis()
        );
    }
}