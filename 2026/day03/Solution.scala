package day03

case class Square(
    bits: Array[Array[Boolean]],
    row: Int = 0,
    col: Int = 0,
    size: Int
):
  def bit(r: Int, c: Int): Boolean =
    bits(row + r)(col + c)

  def hasAllCorners(rotation: Int = 0): Boolean =
    val last = size - 1
    bit(0, rotation) &&
    bit(rotation, last) &&
    bit(last, last - rotation) &&
    bit(last - rotation, 0)

def printForest(input: Square): Unit =
  for r <- 0 until input.size do
    println(
      (0 until input.size)
        .map(c => if input.bit(r, c) then '#' else '.')
        .mkString
    )

def parseMultiline(input: String): Square =
  val bits = input.trim.linesIterator
    .map(_.trim.map(_ == '#').toArray)
    .toArray
  Square(bits, size = bits.length)

def squares(input: Square): Iterator[Square] =
  for
    size <- (2 to input.size).iterator
    r <- (0 to input.size - size).iterator
    c <- (0 to input.size - size).iterator
  yield Square(input.bits, input.row + r, input.col + c, size)

def puzzle1(input: Square): Int =
  squares(input).count(_.hasAllCorners())

def puzzle2(input: Square): Int =
  squares(input)
    .flatMap(sq => (0 to sq.size - 2).map(sq.hasAllCorners(_)))
    .count(identity)
