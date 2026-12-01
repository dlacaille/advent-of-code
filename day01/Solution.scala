package solution

import scala.util.chaining.*

def parseLine(line: String): Int = line.toInt

def countOccurrences(values: List[Int]): List[(Int, Int)] =
  values.groupBy(identity).view.mapValues(_.size).toMap.toList

def puzzle1(values: List[Int]): Int =
  countOccurrences(values).toList
    .sortBy((_, count) => -count)
    .take(3)
    .map((value, _) => value)
    .tap(v => println(s"Three most common: $v"))
    .product

def puzzle2(values: List[Int]): Int =
  countOccurrences(values).toList
    .sortBy((_, count) => count)
    .take(3)
    .map((value, _) => value)
    .tap(v => println(s"Three least common: $v"))
    .product
