package day08

import utils.readInput
import utils.readInputLines

class SolutionSuite extends munit.FunSuite:
  test("lengthAfterStep correctly calculates length"):
    assertEquals(lengthAfterStep(10L, 0L), 10L)
    assertEquals(lengthAfterStep(10L, 3L), 16L)

  test("stepContainingPosition finds the step for a given position"):
    assertEquals(stepContainingPosition(10L, 10L), 1L)
    assertEquals(stepContainingPosition(10L, 12L), 2L)
    assertEquals(stepContainingPosition(10L, 13L), 3L)

  test("sourcePosition maps a position back to its reversed offset"):
    assertEquals(sourcePosition(10L, 13L), 4L)
    assertEquals(sourcePosition(10L, 14L), 3L)
    assertEquals(sourcePosition(10L, 15L), 2L)

  test("charAt resolves characters within and beyond the seed string"):
    assertEquals(charAt("abcde", 0L), 'a')
    assertEquals(charAt("abcde", 4L), 'e')
    assertEquals(charAt("abcde", 5L), 'a')
    assertEquals(charAt("abcde", 11L), 'c')
    assertEquals(charAt("abcde", 12L), 'a')
    assertEquals(charAt("abcde", 59L), 'd')
    assertEquals(charAt("abcde", 60L), 'c')

  test("puzzle1 processes example"):
    assertEquals(password("abcde", 60, 8), "dceacbed")

  test("puzzle1 processes input file"):
    println(s"puzzle1: ${puzzle1(readInput())}")

  test("puzzle2 processes input file"):
    println(s"puzzle2: ${puzzle2(readInput())}")
