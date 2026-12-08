package day07

import utils.readInput
import utils.readInputLines

class SolutionSuite extends munit.FunSuite:
  test("puzzle1 example") {
    assertEquals(
      puzzle1(readInput("example").linesIterator.filter(_.nonEmpty).toList),
      "10185,13797"
    )
  }

  test("puzzle1 processes input file"):
    println(s"puzzle1: ${puzzle1(readInputLines())}")

  test("puzzle2 processes input file"):
    println(s"puzzle2: ${puzzle2(readInputLines())}")
