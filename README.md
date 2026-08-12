# Concurrent Image Scraper

A concurrent Java application that scrapes image URLs from web pages and downloads them using a Producer-Consumer architecture.

The application uses Jsoup for HTML parsing, Java HttpClient for image downloads, BlockingQueue for thread-safe communication, ExecutorService for concurrent processing, SLF4J for structured logging, and JUnit 5 for testing.

---

## Architecture

```text
ImageScraper
      ↓
Download Queue
      ↓
ExecutorService
 ├─ Downloader Worker 1
 ├─ Downloader Worker 2
 ├─ Downloader Worker 3
 └─ Downloader Worker N
      ↓
Write Queue
      ↓
ImageWriter
      ↓
metadata.csv
      ↓
downloaded-images/
```

---

## Features

- Jsoup HTML Parsing
- Producer Consumer Architecture
- BlockingQueue
- ExecutorService
- Configurable Downloader Thread Count
- Multi-threaded Downloading
- Retry Logic (3 Attempts)
- Progress Tracking
- Final Scrape Report
- Dynamic Filename Generation
- Metadata CSV Export
- Java HttpClient
- Structured SLF4J Logging
- JUnit 5 Unit Tests
- Graceful Shutdown using Poison Pills

---

## Tech Stack

- Java 17
- Maven
- Jsoup
- Java HttpClient
- ExecutorService
- BlockingQueue
- SLF4J
- JUnit 5

---

## Run

### Compile

```bash
mvn clean compile
```

### Run with default configuration

```bash
mvn exec:java -Dexec.mainClass=com.anusha.scraper.Main
```

### Run with custom configuration

```bash
mvn exec:java -Dexec.mainClass=com.anusha.scraper.Main -Dexec.args="https://www.nasa.gov/images/ 20 downloaded-images 4"
```

Argument order:

```text
URL maxImages outputFolder downloaderCount
```

### Run Tests

```bash
mvn test
```

---

## Output

Generated artifacts:

```text
downloaded-images/
metadata.csv
```

Example metadata:

```csv
filename,url,sizeBytes
1-nasa-logo.png,https://example.com/image.png,24592
```

---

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

---

## Testing

The project includes unit tests for:

- ScraperConfig
- FileNameExtractor
- DownloadedImage
- ScrapeReport

Execute:

```bash
mvn test
```

---

## Learning Goals

This project demonstrates:

- Java Concurrency
- ExecutorService
- Producer Consumer Pattern
- Thread Coordination
- BlockingQueue
- Poison Pill Shutdown Pattern
- Retry Handling
- Progress Tracking
- Web Scraping with Jsoup
- File Processing
- Structured Logging
- Unit Testing