package day04

import utils.readInputLines

class SolutionSuite extends munit.FunSuite:
  test("solve rgbrgbrgbr"):
    assertEquals(solve("rgbrgbrgbr"), "rgb")

  test("puzzle1 processes input file"):
    println(s"puzzle1: ${puzzle1(readInputLines())}")

  test("puzzle2 processes input file"):
    println(s"puzzle2: ${puzzle2(readInputLines().mkString(""))}")
