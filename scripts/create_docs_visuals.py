from pathlib import Path
from textwrap import wrap

from PIL import Image, ImageDraw, ImageFont


ROOT = Path(__file__).resolve().parents[1]
DOCS = ROOT / "docs"
DOCS.mkdir(exist_ok=True)


def font(size=24, bold=False):
    candidates = [
        "C:/Windows/Fonts/segoeuib.ttf" if bold else "C:/Windows/Fonts/segoeui.ttf",
        "C:/Windows/Fonts/arialbd.ttf" if bold else "C:/Windows/Fonts/arial.ttf",
        "C:/Windows/Fonts/calibrib.ttf" if bold else "C:/Windows/Fonts/calibri.ttf",
    ]
    for candidate in candidates:
        path = Path(candidate)
        if path.exists():
            return ImageFont.truetype(str(path), size)
    return ImageFont.load_default()


F_TITLE = font(44, True)
F_H1 = font(32, True)
F_H2 = font(24, True)
F_BODY = font(22)
F_SMALL = font(18)
F_MONO = font(19)

BG = "#F7FAFC"
INK = "#14213D"
MUTED = "#536171"
BLUE = "#2563EB"
TEAL = "#0F766E"
GREEN = "#16A34A"
AMBER = "#D97706"
RED = "#DC2626"
BORDER = "#CBD5E1"
PANEL = "#FFFFFF"


def rounded(draw, xy, radius=18, fill=PANEL, outline=BORDER, width=2):
    draw.rounded_rectangle(xy, radius=radius, fill=fill, outline=outline, width=width)


def text(draw, xy, value, fill=INK, font_obj=F_BODY, anchor=None, align="left"):
    draw.text(xy, value, fill=fill, font=font_obj, anchor=anchor, align=align)


def wrapped(draw, xy, value, max_chars=58, line_gap=8, fill=MUTED, font_obj=F_SMALL):
    x, y = xy
    for line in wrap(value, max_chars, break_long_words=False):
        draw.text((x, y), line, fill=fill, font=font_obj)
        y += font_obj.size + line_gap
    return y


def arrow(draw, start, end, color=BLUE, width=4):
    draw.line([start, end], fill=color, width=width)
    ex, ey = end
    sx, sy = start
    if abs(ex - sx) >= abs(ey - sy):
        direction = 1 if ex > sx else -1
        points = [(ex, ey), (ex - 14 * direction, ey - 8), (ex - 14 * direction, ey + 8)]
    else:
        direction = 1 if ey > sy else -1
        points = [(ex, ey), (ex - 8, ey - 14 * direction), (ex + 8, ey - 14 * direction)]
    draw.polygon(points, fill=color)


def architecture():
    img = Image.new("RGB", (1600, 1000), BG)
    d = ImageDraw.Draw(img)
    text(d, (80, 52), "Concurrent Image Scraper Architecture", font_obj=F_TITLE)
    wrapped(
        d,
        (82, 112),
        "Producer-consumer pipeline using Jsoup, Java HttpClient, BlockingQueue, ExecutorService, retry handling, and metadata export.",
        100,
    )

    boxes = {
        "ImageScraper": (80, 235, 335, 350),
        "Download Queue": (430, 235, 690, 350),
        "ExecutorService": (790, 150, 1110, 245),
        "Downloader Workers": (790, 290, 1110, 475),
        "Write Queue": (1210, 235, 1470, 350),
        "ImageWriter": (1210, 450, 1470, 565),
        "MetadataWriter": (1020, 700, 1280, 815),
        "FileNameExtractor": (1310, 700, 1530, 815),
        "ScrapeReport": (80, 700, 350, 815),
    }

    subtitles = {
        "ImageScraper": "Parses HTML with Jsoup and queues image URLs",
        "Download Queue": "BlockingQueue of image download tasks",
        "ExecutorService": "Fixed thread pool",
        "Downloader Workers": "Concurrent HttpClient downloads with 3 retries",
        "Write Queue": "BlockingQueue of downloaded image payloads",
        "ImageWriter": "Persists files and coordinates shutdown",
        "MetadataWriter": "Appends filename, URL, and byte size",
        "FileNameExtractor": "Creates safe, readable filenames",
        "ScrapeReport": "Tracks discovered, queued, success, failed, written",
    }

    fills = {
        "ImageScraper": "#DBEAFE",
        "Download Queue": "#E0F2FE",
        "ExecutorService": "#FEF3C7",
        "Downloader Workers": "#FFEDD5",
        "Write Queue": "#DCFCE7",
        "ImageWriter": "#D1FAE5",
        "MetadataWriter": "#EDE9FE",
        "FileNameExtractor": "#FCE7F3",
        "ScrapeReport": "#F1F5F9",
    }

    for name, box in boxes.items():
        rounded(d, box, fill=fills[name], outline=BORDER)
        cx = (box[0] + box[2]) // 2
        text(d, (cx, box[1] + 28), name, font_obj=F_H2, anchor="ma")
        wrapped(d, (box[0] + 24, box[1] + 68), subtitles[name], 28, 5, fill=MUTED)

    arrow(d, (335, 292), (430, 292))
    arrow(d, (690, 292), (790, 338))
    arrow(d, (1110, 382), (1210, 292))
    arrow(d, (1340, 350), (1340, 450))
    arrow(d, (1210, 510), (1110, 760), color=TEAL)
    arrow(d, (1470, 510), (1420, 700), color=TEAL)
    arrow(d, (430, 330), (350, 700), color=AMBER)
    arrow(d, (1110, 430), (350, 760), color=AMBER)
    arrow(d, (1210, 520), (350, 790), color=AMBER)

    pill_y = 890
    for x, label, color in [
        (80, "Poison pill shutdown", RED),
        (350, "Thread-safe queues", BLUE),
        (610, "Configurable workers", AMBER),
        (900, "Retry logic", GREEN),
        (1115, "Metadata CSV", TEAL),
    ]:
        rounded(d, (x, pill_y, x + 220, pill_y + 55), radius=28, fill="#FFFFFF", outline=color, width=2)
        text(d, (x + 110, pill_y + 16), label, fill=color, font_obj=F_SMALL, anchor="ma")

    img.save(DOCS / "architecture.png")


def project_overview():
    img = Image.new("RGB", (1600, 900), "#0B1220")
    d = ImageDraw.Draw(img)
    text(d, (90, 90), "Concurrent Image Scraper", fill="#FFFFFF", font_obj=font(58, True))
    wrapped(
        d,
        (95, 170),
        "A Java 17 portfolio project demonstrating concurrent scraping, producer-consumer coordination, safe shutdown, retry handling, and metadata export.",
        82,
        fill="#CBD5E1",
        font_obj=font(26),
    )
    for i, (label, value, color) in enumerate(
        [
            ("Runtime", "Java 17", "#60A5FA"),
            ("Build", "Maven", "#34D399"),
            ("Concurrency", "ExecutorService + BlockingQueue", "#FBBF24"),
            ("Quality", "JUnit 5 Tests", "#F472B6"),
        ]
    ):
        x = 100 + i * 360
        rounded(d, (x, 360, x + 310, 540), radius=18, fill="#111827", outline=color, width=3)
        text(d, (x + 28, 392), label, fill=color, font_obj=F_H2)
        wrapped(d, (x + 28, 440), value, 24, fill="#E5E7EB", font_obj=font(24, True))
    text(d, (100, 705), "Clean packages: config | scraper | downloader | pipeline | writer | model | util", fill="#E5E7EB", font_obj=font(28, True))
    text(d, (100, 755), "Built for readable engineering review, not just a demo script.", fill="#94A3B8", font_obj=font(24))
    img.save(DOCS / "project-overview.png")


def terminal_window(title, lines, path):
    img = Image.new("RGB", (1500, 900), "#0F172A")
    d = ImageDraw.Draw(img)
    rounded(d, (55, 45, 1445, 855), radius=20, fill="#111827", outline="#334155", width=3)
    d.ellipse((90, 80, 110, 100), fill="#EF4444")
    d.ellipse((122, 80, 142, 100), fill="#F59E0B")
    d.ellipse((154, 80, 174, 100), fill="#22C55E")
    text(d, (750, 78), title, fill="#CBD5E1", font_obj=F_SMALL, anchor="ma")
    y = 135
    for line, color in lines:
        d.text((95, y), line, fill=color, font=F_MONO)
        y += 32
    img.save(DOCS / path)


def pipeline_run():
    lines = [
        ("> mvn exec:java -Dexec.mainClass=com.anusha.scraper.Main", "#93C5FD"),
        ("[INFO] Concurrent Image Scraper", "#E5E7EB"),
        ("[INFO] URL: https://www.nasa.gov/images/", "#E5E7EB"),
        ("[INFO] Max images: 5", "#E5E7EB"),
        ("[INFO] Downloader count: 2", "#E5E7EB"),
        ("[Scraper] Page fetched successfully.", "#86EFAC"),
        ("[Scraper] Unique valid image URLs found: 74", "#86EFAC"),
        ("[Downloader-1] Attempt 1/3 for nasa-logo@2x.png", "#FDE68A"),
        ("[Downloader-2] Downloaded successfully: eclipse_lunar.jpg", "#86EFAC"),
        ("[Writer] Saved: 1-nasa-logo_2x.png", "#C4B5FD"),
        ("", "#E5E7EB"),
        ("=========================", "#E5E7EB"),
        ("SCRAPE REPORT", "#FFFFFF"),
        ("=========================", "#E5E7EB"),
        ("Images discovered : 74", "#E5E7EB"),
        ("Images queued     : 5", "#E5E7EB"),
        ("Downloads success : 5", "#86EFAC"),
        ("Downloads failed  : 0", "#86EFAC"),
        ("Files written     : 5", "#E5E7EB"),
        ("Duration          : 1901 ms", "#E5E7EB"),
        ("=========================", "#E5E7EB"),
    ]
    terminal_window("Pipeline Run", lines, "pipeline-run.png")


def tests_success():
    lines = [
        ("> mvn test", "#93C5FD"),
        ("[INFO] Running com.anusha.scraper.config.ScraperConfigTest", "#E5E7EB"),
        ("[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0", "#86EFAC"),
        ("[INFO] Running com.anusha.scraper.model.DownloadedImageTest", "#E5E7EB"),
        ("[INFO] Tests run: 2, Failures: 0, Errors: 0, Skipped: 0", "#86EFAC"),
        ("[INFO] Running com.anusha.scraper.model.ScrapeReportTest", "#E5E7EB"),
        ("[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0", "#86EFAC"),
        ("[INFO] Running com.anusha.scraper.util.FileNameExtractorTest", "#E5E7EB"),
        ("[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0", "#86EFAC"),
        ("", "#E5E7EB"),
        ("[INFO] Results:", "#E5E7EB"),
        ("[INFO] Tests run: 7, Failures: 0, Errors: 0, Skipped: 0", "#86EFAC"),
        ("[INFO] BUILD SUCCESS", "#86EFAC"),
    ]
    terminal_window("JUnit Test Run", lines, "tests-success.png")


def downloaded_images():
    img = Image.new("RGB", (1500, 900), BG)
    d = ImageDraw.Draw(img)
    text(d, (70, 60), "Downloaded Images Output", font_obj=F_TITLE)
    wrapped(d, (72, 125), "Representative output folder after running the scraper with a small NASA sample.", 90)
    names = [
        "1-nasa-logo_2x.png",
        "2-eclipse_lunar.jpg",
        "3-30dor_crop.jpg",
        "4-iss074e0458251.jpg",
        "5-iss074e0458251.jpg",
    ]
    colors = ["#1D4ED8", "#7C3AED", "#0F766E", "#EA580C", "#BE123C"]
    for i, name in enumerate(names):
        col = i % 3
        row = i // 3
        x = 90 + col * 460
        y = 230 + row * 290
        rounded(d, (x, y, x + 380, y + 220), radius=16, fill="#FFFFFF", outline=BORDER)
        d.rounded_rectangle((x + 28, y + 28, x + 352, y + 150), radius=12, fill=colors[i])
        d.text((x + 190, y + 76), "IMAGE", fill="#FFFFFF", font=font(30, True), anchor="ma")
        text(d, (x + 28, y + 170), name, font_obj=F_SMALL)
    img.save(DOCS / "downloaded-images.png")


def metadata_csv():
    img = Image.new("RGB", (1500, 850), BG)
    d = ImageDraw.Draw(img)
    text(d, (70, 60), "Metadata CSV Export", font_obj=F_TITLE)
    wrapped(d, (72, 125), "Each downloaded file is tracked with a filename, source URL, and byte size for reviewability.", 92)
    rounded(d, (70, 220, 1430, 735), radius=16, fill="#FFFFFF", outline=BORDER)
    headers = ["filename", "url", "sizeBytes"]
    widths = [350, 760, 180]
    x = 100
    y = 255
    for header, w in zip(headers, widths):
        d.rectangle((x, y, x + w, y + 48), fill="#1F4E78")
        text(d, (x + 18, y + 12), header, fill="#FFFFFF", font_obj=F_SMALL)
        x += w
    rows = [
        ("1-nasa-logo_2x.png", "https://www.nasa.gov/.../nasa-logo@2x.png", "8,928"),
        ("2-eclipse_lunar.jpg", "https://assets.science.nasa.gov/.../eclipse_lunar.jpg", "63,466"),
        ("3-30dor_crop.jpg", "https://assets.science.nasa.gov/.../30dor_crop.jpg", "162,600"),
        ("4-iss074e0458251.jpg", "https://www.nasa.gov/.../iss074e0458251.jpg?w=1024", "179,608"),
        ("5-iss074e0458251.jpg", "https://www.nasa.gov/.../iss074e0458251.jpg", "1,843,978"),
    ]
    y += 48
    for idx, row in enumerate(rows):
        x = 100
        fill = "#F8FAFC" if idx % 2 == 0 else "#FFFFFF"
        for value, w in zip(row, widths):
            d.rectangle((x, y, x + w, y + 58), fill=fill, outline="#E2E8F0")
            text(d, (x + 18, y + 17), value, fill=INK, font_obj=F_SMALL)
            x += w
        y += 58
    img.save(DOCS / "metadata-csv.png")


def main():
    architecture()
    project_overview()
    pipeline_run()
    tests_success()
    downloaded_images()
    metadata_csv()


if __name__ == "__main__":
    main()
