package day08

import scala.util.chaining.*
import scala.util.matching.Regex

final val InputRe: Regex =
  """^Seed: (\w+)\nPassword start: (\d+)\nPassword length: (\d+)$""".r

def step(input: String, n: Int): String =
  input + input.drop(n - 1).take(n).reverse

def expandUntil(input: String, desiredLength: Int): String =
  LazyList
    .from(0)
    .scanLeft(input)(step)
    .dropWhile(_.length < desiredLength)
    .head

def password(seed: String, start: Int, length: Int): String =
  expandUntil(seed, start + length).drop(start - 1).take(length)

def parseInput(input: String): (String, Int, Int) =
  input.trim() match
    case InputRe(input, start, length) => (input, start.toInt, length.toInt)
    case _ => throw new IllegalArgumentException(s"Input ${input} is invalid")

def puzzle1(input: String): String =
  input.pipe(parseInput).pipe(password.tupled)

def puzzle2(input: String): String =
  ""
