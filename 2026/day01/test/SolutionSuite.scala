package day01

import utils.readInputLines

val sample = List(
  57, 57, 55, 57, 76, 78, 57, 45, 43, 78, 43, 76, 43, 78, 57, 45, 57, 76, 43,
  43, 76
)

class SolutionSuite extends munit.FunSuite:
  test("puzzle1 computes correct result for sample input"):
    assertEquals(puzzle1(sample), 186276)

  test("puzzle1 processes input file"):
    println(s"puzzle1: ${puzzle1(readInputLines().map(parseLine))}")

  test("puzzle2 computes correct result for sample input"):
    assertEquals(puzzle2(sample), 193050)

  test("puzzle2 processes input file"):
    println(s"puzzle2: ${puzzle2(readInputLines().map(parseLine))}")
