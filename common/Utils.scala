package utils

import java.nio.file.{Files, Path}

def readInput(path: String = "input"): List[String] =
  Files.readString(Path.of(path)).linesIterator.filter(_.nonEmpty).toList
