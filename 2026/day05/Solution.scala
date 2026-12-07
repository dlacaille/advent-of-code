package day05

import scala.collection.mutable

final val appendPattern = """^(\d+)$""".r
final val multiplyPattern = """^\*(\d+)$""".r
final val dividePattern = """^/(\d+)$""".r
final val replacePattern = """^(\d+)->(\d+)$""".r

def isPlainNumber(code: String): Boolean =
  val input = code.drop(1).dropRight(1)
  appendPattern.matches(input)
  || input.startsWith("0->")

def combos[A](items: List[A], len: Int): List[List[A]] =
  if (len == 0) List(Nil)
  else
    for {
      head <- items
      tail <- combos(items, len - 1)
    } yield head :: tail

def append(s: Int, n: Int): Int = if s <= 999 then (s * 10 + n) else s

def multiply(s: Int, n: Int): Int =
  if s != 0 && s * n <= 9999 then (s * n) else s

def divide(s: Int, n: Int): Int = if s != 0 then (s / n) else s

def replace(s: Int, a: Int, b: Int): Int =
  if s != 0 || a == 0 then
    s.toString().replaceAll(a.toString(), b.toString()).toInt
  else s

def oct(s: Int): Int = if s != 0 && s < 4096 then s.toOctalString.toInt else s

def bksp(s: Int): Int = if s != 0 then s / 10 else s

def parseButtonCode(s: Int, code: String): Int =
  val input = code.drop(1).dropRight(1)
  input match
    case appendPattern(n)     => append(s, n.toInt)
    case "oct"                => oct(s)
    case "bksp"               => bksp(s)
    case multiplyPattern(n)   => multiply(s, n.toInt)
    case dividePattern(n)     => divide(s, n.toInt)
    case replacePattern(a, b) => replace(s, a.toInt, b.toInt)
    case _                    =>
      throw new IllegalArgumentException(s"Unknown button code: $code")

def solve(codes: List[String], maxDepth: Int): Int =
  var frontier: Set[Int] =
    codes.filter(isPlainNumber).map(parseButtonCode(0, _)).toSet
  val visited = mutable.Set.from(frontier)

  var depth = 1
  while frontier.nonEmpty && depth < maxDepth do
    val next = (for
      s <- frontier
      c <- codes
    yield parseButtonCode(s, c)).filterNot(visited)
    visited ++= next
    frontier = next
    depth += 1

  visited.iterator.filter(_ != 0).sum

def puzzle1(input: String): Int =
  val codes = input.trim().split(" ").toList
  solve(codes, 3)

def puzzle2(input: String): Int =
  val codes = input.trim().split(" ").toList
  solve(codes, 15)
