# Screenshot Guide

Use this folder for the visual evidence that makes the repository easy to review.

## Required Files

```text
docs/
|-- architecture.png
|-- pipeline-run.png
|-- downloaded-images.png
|-- metadata-csv.png
|-- tests-success.png
`-- project-overview.png
```

## project-overview.png

What should be visible:

- Project name: Concurrent Image Scraper.
- Java 17, Maven, ExecutorService, BlockingQueue, JUnit 5, and SLF4J signals.
- A clean, professional banner style suitable for the top of the README and GitHub social preview.

How to take or create it:

1. Use the generated image from `scripts/create_docs_visuals.py`, or create a custom banner in Canva, Figma, draw.io, or an image generation tool.
2. Keep the title large and readable.
3. Use a 16:9 layout, ideally around 1600 x 900.
4. Save it as `docs/project-overview.png`.

Where it should appear in README:

- Immediately below the badges in the project banner section.

## architecture.png

What should be visible:

- ImageScraper.
- Download Queue.
- ExecutorService.
- Downloader Workers.
- Write Queue.
- ImageWriter.
- MetadataWriter.
- FileNameExtractor.
- ScrapeReport.
- Directional arrows showing the producer-consumer flow.
- Notes for BlockingQueue, configurable workers, retry logic, metadata export, progress tracking, and poison pill shutdown.

How to take or create it:

1. Open draw.io, diagrams.net, Figma, or another diagram tool.
2. Paste the prompt from `docs/architecture-prompt.md`.
3. Generate or manually arrange the architecture diagram.
4. Export as PNG.
5. Save it as `docs/architecture.png`.

Where it should appear in README:

- In the Architecture Diagram section.

## pipeline-run.png

What should be visible:

- Terminal or IntelliJ Run window.
- The command used to run the scraper.
- URL, image limit, output folder, and downloader count if shown.
- Downloader progress logs.
- Final scrape report with discovered, queued, success, failed, files written, and duration.
- A successful process exit or Maven build success line.

How to take it:

1. Run:

   ```bash
   mvn exec:java -Dexec.mainClass=com.anusha.scraper.Main -Dexec.args="https://www.nasa.gov/images/ 5 downloaded-images 2"
   ```

2. Open the terminal or IntelliJ Run window large enough to show the final report.
3. Capture the screen with Snipping Tool or IntelliJ screenshot tooling.
4. Save it as `docs/pipeline-run.png`.

Where it should appear in README:

- In the Execution Example section.

## downloaded-images.png

What should be visible:

- File Explorer or IntelliJ Project view opened to the output folder.
- Several downloaded image files.
- Generated filenames should be readable.
- Avoid showing unrelated desktop folders or private files.

How to take it:

1. Run the scraper with a small limit, such as 5 images.
2. Open the output folder, for example `downloaded-images/`.
3. Use a medium or large icon view if capturing File Explorer.
4. Capture the folder view.
5. Save it as `docs/downloaded-images.png`.

Where it should appear in README:

- In the Output Evidence or Screenshots section.

## metadata-csv.png

What should be visible:

- The metadata CSV opened in Excel, IntelliJ, VS Code, or another table viewer.
- Column headers: `filename`, `url`, `sizeBytes`.
- At least 3 to 5 rows.
- Source URLs and byte sizes should be visible enough to prove metadata export works.

How to take it:

1. Run the scraper so `metadata.csv` is generated.
2. Open `metadata.csv` in a table viewer.
3. Resize columns enough to show the headers and sample values.
4. Capture the table.
5. Save it as `docs/metadata-csv.png`.

Where it should appear in README:

- In the Output Evidence or Screenshots section.

## tests-success.png

What should be visible:

- Maven or IntelliJ test output.
- The `mvn test` command or IntelliJ test runner.
- All tests passing.
- The final summary showing zero failures and zero errors.

How to take it:

1. Run:

   ```bash
   mvn test
   ```

2. Capture the test summary after the run finishes.
3. Save it as `docs/tests-success.png`.

Where it should appear in README:

- In the Testing section.

## Hiring Manager Review Checklist

- The first screen explains the project clearly.
- The architecture diagram can be understood without opening the source code.
- The screenshots prove that the project runs.
- The output screenshots prove that files and metadata are produced.
- The testing screenshot proves quality discipline.
- The README includes exact run commands.
- The repository has topics, a concise description, badges, license, and CI.
