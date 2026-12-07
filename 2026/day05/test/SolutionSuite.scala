package day05

import utils.readInputLines
import scala.concurrent.duration._

class SolutionSuite extends munit.FunSuite:
  override val munitTimeout: Duration = 10.minutes

  test("append adds a number"):
    assertEquals(append(0, 1), 1)
    assertEquals(append(1, 2), 12)
    assertEquals(append(12, 3), 123)

  test("multiply multiplies the screen by a number"):
    assertEquals(multiply(12, 3), 36)

  test("divide divides the screen by a number"):
    assertEquals(divide(12, 2), 6)

  test("divide rounds down"):
    assertEquals(divide(9, 2), 4)

  test("replace replaces all occurrences of a number with another"):
    assertEquals(replace(123, 2, 9), 193)
    assertEquals(replace(1232, 2, 9), 1939)

  test("oct converts the screen to octal"):
    assertEquals(oct(123), 173)
    assertEquals(oct(173), 255)

  test("bksp removes the last digit from the screen"):
    assertEquals(bksp(123), 12)

  test("parseButtonCode processes button codes"):
    assertEquals(parseButtonCode(0, "[1]"), 1)
    assertEquals(parseButtonCode(1, "[2]"), 12)
    assertEquals(parseButtonCode(12, "[3]"), 123)
    assertEquals(parseButtonCode(123, "[bksp]"), 12)

  test("puzzle1 processes example"):
    assertEquals(puzzle1("[9] [*9] [/2] [1->9] [oct] [bksp]"), 4268)

  test("puzzle1 processes input file"):
    println(s"puzzle1: ${puzzle1(readInputLines().head)}")

  test("puzzle2 processes example"):
    assertEquals(puzzle2("[9] [*9] [/2] [1->9] [oct] [bksp]"), 35332647)

  test("puzzle2 processes input file"):
    println(s"puzzle2: ${puzzle2(readInputLines().mkString(""))}")
