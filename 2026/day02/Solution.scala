package day02

import scala.util.chaining.*

enum Color:
  case Red, Orange, Yellow, Green, Blue, Violet

import Color.*

class Robot:
  private var currentColor: Color = Red

  def current: Color = currentColor

  def distanceTo(target: Color): Int =
    val size = Color.values.size
    (target.ordinal - current.ordinal + size) % size match
      case 0        => size
      case distance => distance

  def travelTo(target: Color): Int =
    val steps = distanceTo(target)
    currentColor = target
    steps

def parseChar(char: Char): Color = char match
  case 'r' => Red
  case 'o' => Orange
  case 'y' => Yellow
  case 'g' => Green
  case 'b' => Blue
  case 'v' => Violet
  case _   =>
    throw new IllegalArgumentException(s"Invalid color character: $char")

def parseLine(line: String): List[Color] = line.map(parseChar).toList

def puzzle1(program: List[Color]): Int =
  val robot = Robot()
  program.map(robot.travelTo).sum

def puzzle2(program: List[Color]): Int =
  var currentProgram = program
  val robot = Robot()
  var steps = 0
  while currentProgram.nonEmpty do
    currentProgram = currentProgram.sortBy(robot.distanceTo).reverse
    steps += robot.travelTo(currentProgram.head)
    currentProgram = currentProgram.tail
  steps
