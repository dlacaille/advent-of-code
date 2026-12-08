package day07

import scala.collection.mutable
import scala.util.boundary, boundary.break

final val Num = """([+-]?\d+)"""
final val Id = """(\w+)"""
final val AbsoluteRe = s"""^$Id is at $Num,$Num$$""".r
final val RelativeRe = s"""^$Id is $Num,$Num from $Id$$""".r
final val BetweenRe = s"""^$Id is between $Id and $Id$$""".r

class Pos(x: Int, y: Int):
  override def toString: String = s"$x,$y"
  def tupled = (x, y)

class Node(val id: String, val pos: Pos):
  override def toString: String = s"$id: $pos"

class Grid:
  private val nodes = mutable.Map[String, Node]()

  def exists(id: String): Boolean =
    nodes.contains(id)

  def node(id: String): Node =
    nodes(id)

  def place(id: String, pos: Pos): Unit =
    nodes(id) = Node(id, pos)

sealed trait Instruction:
  def id: String
  def dependencies: Set[String]
  def place(grid: Grid): Unit

object Instruction:

  final case class Absolute(id: String, x: Int, y: Int) extends Instruction:
    val dependencies: Set[String] = Set.empty

    override def place(grid: Grid): Unit =
      grid.place(id, Pos(x, y))

    override def toString: String = s"$id is at $x,$y"

  final case class Relative(id: String, dx: Int, dy: Int, from: String)
      extends Instruction:
    val dependencies: Set[String] = Set(from)

    override def place(grid: Grid): Unit =
      val (x, y) = grid.node(from).pos.tupled
      grid.place(id, Pos(x + dx, y + dy))

    override def toString: String = s"$id is $dx,$dy from $from"

  final case class Between(id: String, a: String, b: String)
      extends Instruction:
    val dependencies: Set[String] = Set(a, b)

    override def place(grid: Grid): Unit =
      val (ax, ay) = grid.node(a).pos.tupled
      val (bx, by) = grid.node(b).pos.tupled
      val between = Pos((ax + bx) / 2, (ay + by) / 2)
      grid.place(id, between)

    override def toString: String = s"$id is between $a and $b"

  final case class Project(id: String, a: String, b: String)
      extends Instruction:
    val dependencies: Set[String] = Set(a, b)

    override def place(grid: Grid): Unit =
      val (ax, ay) = grid.node(a).pos.tupled
      val (bx, by) = grid.node(b).pos.tupled
      grid.place(id, Pos(2 * bx - ax, 2 * by - ay))

    override def toString: String = s"$id is projected from $a to $b"

  def parseInstruction(line: String): List[Instruction] =
    line.trim match {
      case AbsoluteRe(n, x, y)      => List(Absolute(n, x.toInt, y.toInt))
      case RelativeRe(n, dx, dy, f) =>
        List(
          Relative(n, dx.toInt, dy.toInt, f),
          Relative(f, -dx.toInt, -dy.toInt, n)
        )
      case BetweenRe(n, a, b) =>
        List(
          Between(n, a, b),
          Project(b, a, n),
          Project(a, b, n)
        )
      case _ =>
        throw new IllegalArgumentException(s"Invalid instruction: $line")
    }

def solve(input: List[String], target: String): String =
  val instructions = input
    .flatMap(Instruction.parseInstruction)
    .sortBy(i => i.dependencies.size)

  val grid = new Grid

  val toPlace = mutable.Set.from(instructions)
  val placed = mutable.Set.empty[String]

  boundary:
    while toPlace.nonEmpty do
      val current = toPlace.toList
      var progress = false

      for i <- current do
        if i.dependencies.subsetOf(placed) then
          i.place(grid)
          placed += i.id
          toPlace -= i
          progress = true

      if !progress then
        println("Could not place the following instructions:")
        toPlace.foreach(println)
        break()

  grid.node(target).pos.toString

def puzzle1(input: List[String]): String =
  solve(input, "SHOVEL")

def puzzle2(input: List[String]): String =
  solve(input, "X")
