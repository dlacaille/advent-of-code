package day06

import scala.collection.mutable

class Grid:
  private val nodes = mutable.Map[Int, Node]()

  def nodeWithId(id: Int): Node =
    nodes.getOrElseUpdate(id, new Node(id))

  def corners = nodes.values.filter(_.degree == 2).toSeq
  def edges = nodes.values.filter(_.degree == 3).toSeq
  def interior = nodes.values.filter(_.degree == 4).toSeq

  def coordinates(topLeft: Node, node: Node): (Int, Int) =
    val x = node.distance(topLeft)
    val y = node.neighbors.map(_.distance(topLeft)).min
    (x, y)

  def findCenter(): Option[Node] =
    val interiorDistances =
      interior
        .map(node => (corners.map(node.distance), node))
        .find((distances, _) => distances.forall(_ == distances.head))
    interiorDistances.lastOption.map(_._2)

class Node(val id: Int):
  var neighbors: List[Node] = List()

  def degree = neighbors.length

  def connect(neighbor: Node): Unit =
    neighbor.neighbors = this :: neighbor.neighbors
    neighbors = neighbor :: neighbors

  def distance(target: Node): Int = {
    var frontier = List(this)
    val visited = mutable.Set.from(frontier)
    var distance = 0
    while frontier.nonEmpty && !frontier.contains(target) do
      frontier = frontier.flatMap(_.neighbors).filter(visited.add)
      distance += 1
    if frontier.isEmpty then -1 else distance
  }

def parseLine(s: String): List[Int] =
  s.split("-") match
    case Array(root, rest) =>
      val neighbors = rest.split(",").map(_.toInt).toList
      root.toInt :: neighbors
    case _ => throw new IllegalArgumentException(s"Invalid line: $s")

def buildGrid(input: List[String]): Grid =
  val grid = new Grid
  input.map(parseLine).foreach { ids =>
    val nodes = ids.map(grid.nodeWithId)
    nodes.headOption.foreach(head => nodes.tail.foreach(head.connect))
  }
  grid

def puzzle1(input: List[String]): Int =
  buildGrid(input).findCenter().map(_.id).getOrElse(-1)

def puzzle2(input: List[String]): String =
  val grid = buildGrid(input)

  val a = grid.corners.head
  val b = grid.corners.filter(_ != a).minBy(a.distance)
  val n = a.distance(b)

  def local(id: Int): (Int, Int) =
    val node = grid.nodeWithId(id)
    val (dA, dB) = (a.distance(node), b.distance(node))
    val x = (dA - dB + n) / 2
    (x, dA - x)

  val orientations =
    for
      swap <- List(false, true)
      sx <- List(1, -1)
      sy <- List(1, -1)
    yield (p: (Int, Int)) =>
      val (u, v) = if swap then p.swap else p

      (sx * u, sy * v)

  val targets = Map(1 -> (47, 30), 2 -> (29, 59), 3 -> (56, 35))
  val (ax, ay) = targets(1)
  val results = orientations.flatMap { orient =>
    val (x1, y1) = orient(local(1))
    val (dx, dy) = (ax - x1, ay - y1)

    def place(id: Int): (Int, Int) =
      val (x, y) = orient(local(id))
      (x + dx, y + dy)

    Option.when(targets.forall((id, pos) => place(id) == pos))(place(2026))
  }

  val (x, y) = results.head
  s"$x,$y"
