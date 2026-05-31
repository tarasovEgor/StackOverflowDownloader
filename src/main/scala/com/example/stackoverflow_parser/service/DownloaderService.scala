package com.example.stackoverflow_parser.service

import cats.effect.IO
import cats.effect.std.Semaphore
import cats.syntax.all.*
import io.circe.syntax.*
import java.nio.file.{Files, Paths}
import com.example.stackoverflow_parser.client.StackOverflowClient
import com.example.stackoverflow_parser.config.AppConfig
import com.example.stackoverflow_parser.model.StackOverflowResponse

class DownloaderService(client: StackOverflowClient, config: AppConfig):

  def run(): IO[Unit] =
    Semaphore[IO](config.maxParallelRequests).flatMap { semaphore =>
      config.tags.parTraverse { tag =>
        semaphore.permit.surround(processTag(tag))
      }.void
    }

  private def processTag(tag: String): IO[Unit] =
    (1 to config.pages).toList.traverse { page =>
      fetchAndSave(tag, page)
    }.void

  private def fetchAndSave(tag: String, page: Int): IO[Unit] =
    for
      response <- client.fetchPage(tag, page, config)
      _        <- saveToFile(tag, page, response)
      _        <- IO.println(s"Saved: tag=$tag page=$page items=${response.items.size}")
    yield ()

  private def saveToFile(tag: String, page: Int, response: StackOverflowResponse): IO[Unit] =
    IO.blocking {
      val dir = Paths.get(config.outputPath, tag)
      Files.createDirectories(dir)
      val filePath = dir.resolve(s"page_$page.json")
      Files.writeString(filePath, response.asJson.spaces2)
    }