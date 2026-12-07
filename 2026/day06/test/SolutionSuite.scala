package day06

import utils.readInputLines

class SolutionSuite extends munit.FunSuite:
  test("puzzle1 processes example"):
    assertEquals(puzzle1(readInputLines("example")), 6)

  test("puzzle1 processes input file"):
    println(s"puzzle1: ${puzzle1(readInputLines())}")

  test("puzzle2 processes input file"):
    println(s"puzzle2: ${puzzle2(readInputLines())}")
