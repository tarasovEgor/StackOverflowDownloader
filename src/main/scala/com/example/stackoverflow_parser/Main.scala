package com.example.stackoverflow_parser

import cats.effect.{IO, IOApp}
import sttp.client3.asynchttpclient.cats.AsyncHttpClientCatsBackend
import com.example.stackoverflow_parser.config.AppConfig
import com.example.stackoverflow_parser.client.StackOverflowClient
import com.example.stackoverflow_parser.service.DownloaderService

object Main extends IOApp.Simple:

  def run: IO[Unit] =
    val config = AppConfig.load()

    IO.println(s"Config loaded: $config")

    AsyncHttpClientCatsBackend.resource[IO]().use { backend =>
      val client  = StackOverflowClient(backend)
      val service = DownloaderService(client, config)
      service.run()
    }