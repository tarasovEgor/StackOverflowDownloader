package com.example.stackoverflow_parser.client

import cats.effect.IO
import sttp.client3.*
import sttp.client3.circe.*
import com.example.stackoverflow_parser.model.StackOverflowResponse
import com.example.stackoverflow_parser.config.AppConfig

class StackOverflowClient(backend: SttpBackend[IO, Any]):

  private val BaseUrl = "https://api.stackexchange.com/2.3/search"

  def fetchPage(tag: String, page: Int, config: AppConfig): IO[StackOverflowResponse] =
    val request = basicRequest
      .get(
        uri"$BaseUrl?page=$page&pagesize=${config.pageSize}&order=${config.order}&sort=${config.sort}&tagged=$tag&site=stackoverflow"
      )
      .response(asJson[StackOverflowResponse])

    backend.send(request).flatMap { response =>
      response.body match
        case Right(data) => IO.pure(data)
        case Left(error) => IO.raiseError(new RuntimeException(s"API error for tag=$tag page=$page: $error"))
    }