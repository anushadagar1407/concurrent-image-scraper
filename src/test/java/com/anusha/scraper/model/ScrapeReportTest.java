package com.anusha.scraper.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ScrapeReportTest {

    @Test
    void shouldTrackScrapeProgress() {

        ScrapeReport report =
                new ScrapeReport();

        report.setImagesDiscovered(10);
        report.incrementImagesQueued();
        report.incrementImagesQueued();
        report.incrementDownloadsSucceeded();
        report.incrementDownloadsFailed();
        report.incrementFilesWritten();
        report.markFinished();

        assertEquals(
                10,
                report.getImagesDiscovered()
        );

        assertEquals(
                2,
                report.getImagesQueued()
        );

        assertEquals(
                1,
                report.getDownloadsSucceeded()
        );

        assertEquals(
                1,
                report.getDownloadsFailed()
        );

        assertEquals(
                2,
                report.getDownloadsCompleted()
        );

        assertEquals(
                1,
                report.getFilesWritten()
        );

        assertTrue(
                report.getDurationMillis() >= 0
        );
    }
}