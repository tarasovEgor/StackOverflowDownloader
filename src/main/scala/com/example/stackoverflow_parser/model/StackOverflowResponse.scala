package com.example.stackoverflow_parser.model

import io.circe.{Decoder, Encoder}
import io.circe.generic.semiauto.*

case class Question(
                     questionId: Long,
                     title: String,
                     tags: List[String],
                     score: Int,
                     isAnswered: Boolean,
                     viewCount: Int,
                     link: String
                   )

object Question:
  given Decoder[Question] = Decoder.instance { c =>
    for
      questionId  <- c.downField("question_id").as[Long]
      title       <- c.downField("title").as[String]
      tags        <- c.downField("tags").as[List[String]]
      score       <- c.downField("score").as[Int]
      isAnswered  <- c.downField("is_answered").as[Boolean]
      viewCount   <- c.downField("view_count").as[Int]
      link        <- c.downField("link").as[String]
    yield Question(questionId, title, tags, score, isAnswered, viewCount, link)
  }

  given Encoder[Question] = deriveEncoder[Question]


case class StackOverflowResponse(
                                  items: List[Question],
                                  hasMore: Boolean,
                                  quotaMax: Int,
                                  quotaRemaining: Int
                                )

object StackOverflowResponse:
  given Decoder[StackOverflowResponse] = Decoder.instance { c =>
    for
      items          <- c.downField("items").as[List[Question]]
      hasMore        <- c.downField("has_more").as[Boolean]
      quotaMax       <- c.downField("quota_max").as[Int]
      quotaRemaining <- c.downField("quota_remaining").as[Int]
    yield StackOverflowResponse(items, hasMore, quotaMax, quotaRemaining)
  }

  given Encoder[StackOverflowResponse] = deriveEncoder[StackOverflowResponse]