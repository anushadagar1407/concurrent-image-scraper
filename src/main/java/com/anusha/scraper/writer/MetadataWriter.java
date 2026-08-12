package com.anusha.scraper.writer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class MetadataWriter {

    private static final Logger log =
            LoggerFactory.getLogger(MetadataWriter.class);

    private static final String FILE_NAME = "metadata.csv";

    static {

        File file =
                new File(FILE_NAME);

        if (!file.exists()) {

            try (FileWriter writer =
                         new FileWriter(FILE_NAME)) {

                writer.write(
                        "filename,url,sizeBytes\n"
                );

                log.info("Created metadata file: {}", FILE_NAME);

            } catch (IOException e) {

                log.error("Failed to create metadata file.", e);
            }
        }
    }

    private MetadataWriter() {
    }

    public static synchronized void write(
            String filename,
            String url,
            int sizeBytes
    ) {

        try (FileWriter writer =
                     new FileWriter(
                             FILE_NAME,
                             true
                     )) {

            writer.write(
                    filename + ","
                            + url + ","
                            + sizeBytes + "\n"
            );

        } catch (IOException e) {

            log.error(
                    "Failed to write metadata for file: {}",
                    filename,
                    e
            );
        }
    }
}