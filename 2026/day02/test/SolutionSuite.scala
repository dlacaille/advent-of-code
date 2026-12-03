package day02

import utils.readInputLines
import day02.Color.*

val sample = List(
  57, 57, 55, 57, 76, 78, 57, 45, 43, 78, 43, 76, 43, 78, 57, 45, 57, 76, 43,
  43, 76
)

class SolutionSuite extends munit.FunSuite:
  test("robot travels to correct color and counts steps"):
    assertEquals(Robot().travelTo(Orange), 1)
    assertEquals(Robot().travelTo(Yellow), 2)
    assertEquals(Robot().travelTo(Green), 3)
    assertEquals(Robot().travelTo(Blue), 4)
    assertEquals(Robot().travelTo(Violet), 5)
    assertEquals(Robot().travelTo(Red), 6)

  test("robot travels multiple times"):
    val robot = Robot()
    assertEquals(robot.travelTo(Orange), 1)
    assertEquals(robot.current, Orange)
    assertEquals(robot.travelTo(Blue), 3)
    assertEquals(robot.current, Blue)
    assertEquals(robot.travelTo(Blue), 6)
    assertEquals(robot.current, Blue)
    assertEquals(robot.travelTo(Violet), 1)
    assertEquals(robot.current, Violet)
    assertEquals(robot.travelTo(Blue), 5)
    assertEquals(robot.current, Blue)

  test("puzzle1 computes correct result for sample input"):
    assertEquals(puzzle1(parseLine("obbvb")), 16)
    assertEquals(puzzle1(parseLine("roygbv")), 11)
    assertEquals(puzzle1(parseLine("vbgyor")), 30)
    assertEquals(puzzle1(parseLine("vvvvvv")), 35)

  test("puzzle1 processes input file"):
    println(s"puzzle1: ${puzzle1(parseLine(readInputLines()(0)))}")

  test("puzzle2 computes correct result for sample input"):
    assertEquals(puzzle2(parseLine("vrvbvg")), 33)
    assertEquals(puzzle2(parseLine("groovyyoyo")), 55)
    assertEquals(puzzle2(parseLine("roygbvroygbvroygbv")), 103)

  test("puzzle2 processes input file"):
    println(s"puzzle2: ${puzzle2(parseLine(readInputLines()(0)))}")
