package utils

import java.nio.file.{Files, Path}

def readInput(path: String = "input"): String =
  Files.readString(Path.of(path))

def readInputLines(path: String = "input"): List[String] =
  readInput(path).linesIterator.filter(_.nonEmpty).toList
