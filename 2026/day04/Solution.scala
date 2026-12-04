package day04

import scala.collection.immutable.Queue

final val colors = "roygbv"

def candidate(barcode: String, period: Int): Option[String] =
  val pattern = Array.fill(period)('?')
  var i = 0
  while i < barcode.length do
    val c = barcode(i)
    if c != '?' then
      val slot = i % period
      if pattern(slot) == '?' then pattern(slot) = c
      else if pattern(slot) != c then return None
    i += 1
  Some(String(pattern).replace('?', colors.head))

def solve(barcode: String): String =
  (1 to barcode.length).iterator
    .flatMap(candidate(barcode, _))
    .nextOption()
    .get

def puzzle1(input: List[String]): Int =
  input.map(solve).map(_.length).sum

def puzzle2(input: String): Int =
  solve(input).length
