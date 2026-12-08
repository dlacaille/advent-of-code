package day07

import breeze.linalg.*

final val Num = """([+-]?\d+)"""
final val Id = """(\w+)"""
final val AbsoluteRe = s"""^$Id is at $Num,$Num$$""".r
final val RelativeRe = s"""^$Id is $Num,$Num from $Id$$""".r
final val BetweenRe = s"""^$Id is between $Id and $Id$$""".r

case class Equation(terms: List[(String, Double)], rhsX: Double, rhsY: Double):
  // Get the coefficient of a specific location in the equation
  def coefficient(location: String): Double =
    terms.collect { case (`location`, c) => c }.sum

object Equation:
  def parse(line: String): Equation = line.trim match
    // a = (x, y)
    case AbsoluteRe(a, x, y) =>
      Equation(List(a -> 1.0), x.toDouble, y.toDouble)
    // a - b = (dx, dy)
    case RelativeRe(a, dx, dy, b) =>
      Equation(List(a -> 1.0, b -> -1.0), dx.toDouble, dy.toDouble)
    // 2a - b - c = (0, 0)
    case BetweenRe(a, b, c) =>
      Equation(List(a -> 2.0, b -> -1.0, c -> -1.0), 0.0, 0.0)
    case _ =>
      throw IllegalArgumentException(s"Invalid instruction: $line")

def solve(input: List[String], target: String): String =
  val eqs = input.map(Equation.parse)
  val locations = eqs.flatMap(_.terms.map(_._1)).distinct
  val t = locations.indexOf(target)

  // Set up equations for each location, then solve for x and y separately.
  val a = DenseMatrix.tabulate(eqs.size, locations.size)((r, c) =>
    eqs(r).coefficient(locations(c))
  )
  // a * x = bx
  val bx = DenseVector.tabulate(eqs.size)(eqs(_).rhsX)
  // a * y = by
  val by = DenseVector.tabulate(eqs.size)(eqs(_).rhsY)

  // Solve for x and y using linear algebra
  val x = a \ bx
  val y = a \ by

  // Return the coordinates of the target location
  val tx = x(t)
  val ty = y(t)

  s"${math.round(tx)},${math.round(ty)}"

def puzzle1(input: List[String]): String =
  solve(input, "SHOVEL")

def puzzle2(input: List[String]): String =
  solve(input, "X")
