ThisBuild / scalaVersion := "3.3.7"
ThisBuild / version      := "0.1.0"

Compile / run / fork := true

lazy val root = (project in file("."))
  .settings(
    name := "stackoverflow-downloader",
    libraryDependencies ++= Seq(
      // HTTP client
      "com.softwaremill.sttp.client3" %% "core"                          % "3.11.0",
      "com.softwaremill.sttp.client3" %% "cats"                          % "3.11.0",
      "com.softwaremill.sttp.client3" %% "async-http-client-backend-cats" % "3.11.0",

      // JSON
      "io.circe" %% "circe-core"    % "0.14.15",
      "io.circe" %% "circe-generic" % "0.14.15",
      "io.circe" %% "circe-parser"  % "0.14.15",
      "com.softwaremill.sttp.client3" %% "circe" % "3.11.0",

      // Config
      "com.github.pureconfig" %% "pureconfig-core" % "0.17.10",

      // Cats Effect
      "org.typelevel" %% "cats-effect" % "3.7.0",

      // Logging
      "org.slf4j" % "slf4j-simple" % "2.0.18"
    )
  )