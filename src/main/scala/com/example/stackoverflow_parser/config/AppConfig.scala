package com.example.stackoverflow_parser.config

import pureconfig.*

case class AppConfig(
                      tags: List[String],
                      pages: Int,
                      pageSize: Int,
                      sort: String,
                      order: String,
                      outputPath: String,
                      maxParallelRequests: Int
                    ) derives ConfigReader

object AppConfig:
  def load(): AppConfig =
    ConfigSource.default.at("app").loadOrThrow[AppConfig]