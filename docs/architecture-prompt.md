# Architecture Diagram Prompt

Paste this prompt into draw.io AI, diagrams.net AI, Figma AI, or an image generation tool to recreate `docs/architecture.png`.

```text
Create a clean professional software architecture diagram for a Java 17 Maven project named "Concurrent Image Scraper".

Style:
- Modern GitHub portfolio style.
- White or very light background.
- Clean rounded rectangles.
- Clear left-to-right pipeline.
- Use blue for scraping and queueing, orange for worker concurrency, green for writing/output, and gray/purple for reporting and metadata.
- Keep the diagram readable at GitHub README width.
- Use short labels and concise annotations.

Main components to include:

1. ImageScraper
   - Annotation: "Parses HTML with Jsoup"
   - Annotation: "Discovers image URLs"

2. Download Queue
   - Annotation: "BlockingQueue<ImageToDownload>"
   - Show it between ImageScraper and ExecutorService.

3. ExecutorService
   - Annotation: "Configurable fixed thread pool"
   - Show it controlling multiple downloader workers.

4. Downloader Workers
   - Show 3 worker boxes grouped together:
     - Downloader Worker 1
     - Downloader Worker 2
     - Downloader Worker N
   - Annotation: "Java HttpClient"
   - Annotation: "Retry logic: 3 attempts"
   - Arrows should show workers consuming from Download Queue and producing to Write Queue.

5. Write Queue
   - Annotation: "BlockingQueue<DownloadedImage>"
   - Place it after Downloader Workers.

6. ImageWriter
   - Annotation: "Writes image files to output folder"
   - Show output folder label: "downloaded-images/"

7. MetadataWriter
   - Annotation: "Exports filename, source URL, and byte size"
   - Show output file label: "metadata.csv"

8. FileNameExtractor
   - Annotation: "Generates safe, readable filenames"
   - Show it as a helper used by ImageWriter and MetadataWriter.

9. ScrapeReport
   - Annotation: "Tracks discovered, queued, success, failed, written, duration"
   - Show dotted or secondary arrows from ImageScraper, Downloader Workers, and ImageWriter into ScrapeReport.

10. Shutdown Flow
    - Add a small label near queues: "Poison pill shutdown pattern"
    - Show it as a small control signal, not as the main data flow.

Flow:
- ImageScraper -> Download Queue -> ExecutorService -> Downloader Workers -> Write Queue -> ImageWriter.
- ImageWriter -> downloaded-images/.
- MetadataWriter -> metadata.csv.
- FileNameExtractor supports output naming.
- ScrapeReport receives progress updates from scraper, downloader workers, and writer.

Title:
"Concurrent Image Scraper Architecture"

Footer note:
"Producer-consumer pipeline with BlockingQueue, ExecutorService, retry handling, metadata export, and graceful shutdown."
```
