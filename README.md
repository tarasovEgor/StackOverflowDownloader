# StackOverflow Downloader

Asynchronous service for downloading questions from StackOverflow by tags via [Search API](https://api.stackexchange.com/docs/search).

## Tech Stack

- **Scala 3.3.x**
- **Cats Effect 3** — asynchronous execution and concurrency control
- **sttp** — HTTP client
- **circe** — JSON serialization/deserialization
- **PureConfig** — configuration management

## Configuration

Edit `src/main/resources/application.conf`:

| Parameter               | Description                              | Default               |
|-------------------------|------------------------------------------|-----------------------|
| `tags`                  | List of tags to search                   | scala, cats-effect, zio |
| `pages`                 | Number of pages per tag (N)              | 3                     |
| `page-size`             | Number of items per page (M)             | 10                    |
| `sort`                  | Sort field                               | activity              |
| `order`                 | Sort order                               | desc                  |
| `output-path`           | Path to save results                     | ./output              |
| `max-parallel-requests` | Max number of parallel requests          | 3                     |

## Requirements

- JDK 21
- sbt 1.10+

## Run

```bash
sbt run
```

Results are saved to `output/<tag>/page_<N>.json`.

## Output Structure

```
output/
  scala/
    page_1.json
    page_2.json
    page_3.json
  cats-effect/
    page_1.json
    ...
  zio/
    page_1.json
    ...
```