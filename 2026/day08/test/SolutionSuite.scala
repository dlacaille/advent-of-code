package day08

import utils.readInput
import utils.readInputLines

class SolutionSuite extends munit.FunSuite:
  test("steps produce correct strings"):
    assertEquals(step("abcde", 1), "abcdea")
    assertEquals(step("abcdea", 2), "abcdeacb")
    assertEquals(step("abcdeacb", 3), "abcdeacbedc")

  test("expandUntil produces correct string"):
    assertEquals(
      expandUntil("abcde", 68),
      "abcdeacbedccaedebcaecdebcaaccdebcdeaccdebbedeaccdeacbedeaccdceacbedeacc"
    )

  test("puzzle1 processes example"):
    assertEquals(password("abcde", 60, 8), "dceacbed")

  test("puzzle1 processes input file"):
    println(s"puzzle1: ${puzzle1(readInput())}")

  test("puzzle2 processes input file"):
    println(s"puzzle2: ${puzzle2(readInput())}")
