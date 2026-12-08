package day08

import scala.util.chaining.*
import scala.util.matching.Regex

final val InputRe: Regex =
  """^Seed: (\w+)\nPassword start: (\d+)\nPassword length: (\d+)$""".r

def lengthAfterStep(seedLength: Long, step: Long): Long =
  seedLength + step * (step + 1) / 2

def stepContainingPosition(seedLength: Long, position: Long): Long =
  val needed = position - seedLength + 1
  math.ceil((math.sqrt(1 + 8.0 * needed) - 1) / 2).toLong

def sourcePosition(seedLength: Long, position: Long): Long =
  val step = stepContainingPosition(seedLength, position)
  val chunkStart = lengthAfterStep(seedLength, step - 1)
  val offsetInChunk = position - chunkStart
  val sourceStart = step - 1
  sourceStart + (step - 1 - offsetInChunk)

def charAt(seed: String, position: Long): Char =
  var current = position
  // Iterate backwards until we reach a position in the seed string
  while (current >= seed.length)
    current = sourcePosition(seed.length, current)
  seed(current.toInt)

def password(seed: String, start: Long, length: Int): String =
  (start - 1 until start - 1 + length).map(charAt(seed, _)).mkString

def parseInput(input: String): (String, Long, Int) =
  input.trim() match
    case InputRe(input, start, length) => (input, start.toInt, length.toInt)
    case _ => throw new IllegalArgumentException(s"Input ${input} is invalid")

def puzzle1(input: String): String =
  input.pipe(parseInput).pipe(password.tupled)

def puzzle2(input: String): String =
  val (seed, start, length) = parseInput(input)
  password(seed, start + 100000000000000L, length)
