# Concurrent Image Scraper

![Build](https://github.com/anushadagar1407/concurrent-image-scraper/actions/workflows/maven.yml/badge.svg)
![Java](https://img.shields.io/badge/Java-17-blue)
![Maven](https://img.shields.io/badge/Build-Maven-C71A36)
![JUnit](https://img.shields.io/badge/Tests-JUnit%205-25A162)
![License](https://img.shields.io/badge/License-MIT-green)
![SLF4J](https://img.shields.io/badge/Logging-SLF4J-6B7280)

![Concurrent Image Scraper project overview](docs/project-overview.png)

**Concurrent Image Scraper** is a Java 17 portfolio project that demonstrates a production-style concurrent scraping pipeline using Jsoup, Java HttpClient, BlockingQueue, ExecutorService workers, retry-safe downloads, metadata export, structured logging, and JUnit-tested components.

It is designed to show clean software engineering fundamentals: package organization, concurrency control, producer-consumer coordination, graceful shutdown, observability, and reviewable output artifacts.

## Architecture Diagram

![Concurrent Image Scraper architecture](docs/architecture.png)

The pipeline separates scraping, downloading, file writing, metadata writing, and reporting into clear responsibilities.

```text
ImageScraper
  -> Download Queue
  -> ExecutorService
  -> Downloader Workers
  -> Write Queue
  -> ImageWriter
  -> downloaded-images/
  -> metadata.csv
  -> ScrapeReport
```

The editable architecture prompt for draw.io AI or image generation tools is available in [docs/architecture-prompt.md](docs/architecture-prompt.md).

## Features

- Java 17 Maven application
- Jsoup HTML parsing
- Java HttpClient image downloading
- Producer-consumer architecture
- BlockingQueue-based pipeline coordination
- ExecutorService with configurable downloader worker count
- Multiple downloader workers
- Retry logic with 3 attempts
- Dynamic filename generation
- Metadata CSV export
- Progress tracking and final scrape report
- Poison pill shutdown pattern
- SLF4J logging
- JUnit 5 unit tests
- Clean package structure

## Screenshots

| Screenshot | What It Should Show | README Placement |
| --- | --- | --- |
| [docs/project-overview.png](docs/project-overview.png) | Project title, Java/Maven/concurrency/testing stack, and portfolio positioning. | Top banner section |
| [docs/architecture.png](docs/architecture.png) | ImageScraper, queues, ExecutorService, workers, writers, FileNameExtractor, and ScrapeReport flow. | Architecture Diagram |
| [docs/pipeline-run.png](docs/pipeline-run.png) | Terminal or IntelliJ Run window with a successful scraper execution and final report. | Execution Example |
| [docs/downloaded-images.png](docs/downloaded-images.png) | Output folder containing downloaded image files with generated filenames. | Output Evidence |
| [docs/metadata-csv.png](docs/metadata-csv.png) | CSV opened as a table with filename, URL, and sizeBytes columns. | Output Evidence |
| [docs/tests-success.png](docs/tests-success.png) | Maven or IntelliJ test run showing all JUnit tests passing. | Testing |

Detailed capture instructions are documented in [docs/SCREENSHOT_GUIDE.md](docs/SCREENSHOT_GUIDE.md).

## IntelliJ IDEA Setup

This repository includes shareable IntelliJ IDEA run configurations under `.idea/runConfigurations/`.

- `Maven Compile`: runs `mvn clean compile`.
- `Maven Test`: runs `mvn test`.
- `Maven Run Scraper`: runs the scraper through Maven with a small sample configuration.
- `Run Scraper`: runs `com.anusha.scraper.Main` directly from IntelliJ.

Open the repository as a Maven project, use a Java 17 compatible SDK, and run any of the configurations from the IntelliJ toolbar.

## Execution Example

Compile the project:

```bash
mvn clean compile
```

Run with default configuration:

```bash
mvn exec:java -Dexec.mainClass=com.anusha.scraper.Main
```

Run with a custom URL, image limit, output folder, and downloader count:

```bash
mvn exec:java -Dexec.mainClass=com.anusha.scraper.Main -Dexec.args="https://www.nasa.gov/images/ 20 downloaded-images 4"
```

Argument order:

```text
URL maxImages outputFolder downloaderCount
```

![Pipeline run screenshot](docs/pipeline-run.png)

## Output Evidence

The scraper produces image files and a metadata CSV for review.

```text
downloaded-images/
metadata.csv
```

![Downloaded images screenshot](docs/downloaded-images.png)

![Metadata CSV screenshot](docs/metadata-csv.png)

## Example Scrape Report

```text
=========================
SCRAPE REPORT
=========================
Images discovered : 74
Images queued     : 20
Downloads success : 19
Downloads failed  : 1
Files written     : 19
Duration          : 2664 ms
=========================
```

## Testing

Run the unit test suite:

```bash
mvn test
```

The test suite covers configuration validation, downloaded image modeling, scrape report tracking, and filename extraction.

![JUnit test success screenshot](docs/tests-success.png)

## Project Structure

```text
concurrent-image-scraper/
|-- .github/
|   `-- workflows/
|       `-- maven.yml
|-- docs/
|   |-- architecture.png
|   |-- architecture-prompt.md
|   |-- downloaded-images.png
|   |-- metadata-csv.png
|   |-- pipeline-run.png
|   |-- project-overview.png
|   |-- SCREENSHOT_GUIDE.md
|   `-- tests-success.png
|-- scripts/
|   `-- create_docs_visuals.py
|-- src/
|   |-- main/java/com/anusha/scraper/
|   |   |-- config/
|   |   |-- downloader/
|   |   |-- model/
|   |   |-- pipeline/
|   |   |-- scraper/
|   |   |-- util/
|   |   |-- writer/
|   |   `-- Main.java
|   `-- test/java/com/anusha/scraper/
|-- pom.xml
|-- README.md
`-- LICENSE
```

## Learning Outcomes

- Designed a producer-consumer workflow with BlockingQueue.
- Coordinated concurrent download workers through ExecutorService.
- Applied graceful shutdown using poison pill messages.
- Added retry handling for network operations.
- Separated scraping, downloading, writing, metadata, configuration, and reporting concerns.
- Built a Maven-based Java project with repeatable tests and CI-ready structure.
- Presented engineering work through diagrams, screenshots, run evidence, and readable documentation.

## GitHub Repository Metadata

Suggested repository description:

```text
A Java 17 concurrent image scraping pipeline using Jsoup, HttpClient, BlockingQueue, ExecutorService workers, retry logic, metadata CSV export, SLF4J logging, and JUnit 5 tests.
```

Suggested topics:

```text
java, java17, maven, concurrency, multithreading, executorservice, blockingqueue, producer-consumer, web-scraper, image-scraper, jsoup, httpclient, slf4j, junit5, portfolio-project
```

Suggested thumbnail/banner concept:

```text
A clean dark technical banner titled "Concurrent Image Scraper" with a left-to-right pipeline: HTML page -> ImageScraper -> queue -> worker pool -> image files + metadata.csv. Add small Java 17, Maven, JUnit 5, and SLF4J labels. Keep the style modern, high contrast, recruiter-friendly, and suitable for a pinned GitHub repository preview.
```

## Portfolio Review

For a GitHub portfolio project, the documentation is strongest when the README gives a reviewer proof in under one minute: what the project does, how it is designed, how to run it, what the output looks like, and whether tests pass.

This repository now has the core presentation assets a hiring manager expects:

- A strong project banner.
- A readable architecture diagram.
- Execution evidence.
- Output evidence.
- Test evidence.
- Clear package organization.
- Badges and CI setup.
- Repository description and topics.

Before pinning this repository on GitHub, replace any representative screenshots with real screenshots from your latest local run, especially `pipeline-run.png`, `downloaded-images.png`, `metadata-csv.png`, and `tests-success.png`.
