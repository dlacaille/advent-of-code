package day03

import utils.readInput

class SolutionSuite extends munit.FunSuite:
  test("puzzle1 finds 1 square in examples"):
    assertEquals(
      puzzle1(parseMultiline("""
        #...#
        .....
        .....
        .....
        #...#
      """)),
      1
    )
    assertEquals(
      puzzle1(parseMultiline("""
        .#..#
        .....
        .....
        .#..#
        .....
      """)),
      1
    )
    assertEquals(
      puzzle1(parseMultiline("""
        .....
        .....
        .##..
        .##..
        .....
      """)),
      1
    )
    assertEquals(
      puzzle1(parseMultiline("""
        #.###
        .##.#
        ##.##
        .#.#.
        .##.#
      """)),
      1
    )

  test("puzzle1 finds 2 squares in examples"):
    assertEquals(
      puzzle1(parseMultiline("""
        #..#
        .##.
        .##.
        #..#
      """)),
      2
    )
    assertEquals(
      puzzle1(parseMultiline("""
        #...#
        .....
        ..#.#
        .....
        #.#.#
      """)),
      2
    )
    assertEquals(
      puzzle1(parseMultiline("""
        #...#..
        .......
        ..#...#
        .......
        #...#..
        .......
        ..#...#
      """)),
      2
    )
    assertEquals(
      puzzle1(parseMultiline("""
        .##..
        .##.#
        .....
        #.##.
        ..##.
      """)),
      2
    )

  test("puzzle1 finds 5 squares in example"):
    assertEquals(
      puzzle1(parseMultiline("""
        #.#.#
        .....
        #.#.#
        .....
        #.#.#
      """)),
      5
    )

  test("puzzle1 finds 30 squares in example"):
    assertEquals(
      puzzle1(parseMultiline("""
        #####
        #####
        #####
        #####
        #####
      """)),
      30
    )

  test("puzzle1 processes input file"):
    println(s"puzzle1: ${puzzle1(parseMultiline(readInput()))}")

  test("puzzle2 finds an unrotated square in example"):
    assertEquals(
      puzzle2(parseMultiline("""
        #...#
        .....
        .....
        .....
        #...#
      """)),
      1
    )

  test("puzzle2 finds 1 rotated square in examples"):
    assertEquals(
      puzzle2(parseMultiline("""
        .#...
        ....#
        .....
        #....
        ...#.
      """)),
      1
    )

    assertEquals(
      puzzle2(parseMultiline("""
        ..#..
        .....
        #...#
        .....
        ..#..
      """)),
      1
    )

    assertEquals(
      puzzle2(parseMultiline("""
        ....#..
        .......
        #......
        .......
        ......#
        .......
        ..#....
      """)),
      1
    )

  test("puzzle2 finds multiple rotated squares in examples"):
    assertEquals(
      puzzle2(parseMultiline("""
        #..#..#
        .......
        .......
        #..#..#
        .......
        .......
        #..#..#
      """)),
      6
    )
    assertEquals(
      puzzle2(parseMultiline("""
        ..#....
        ....#..
        .#....#
        ...#...
        #....#.
        ..#....
        ....#..
      """)),
      6
    )
    assertEquals(
      puzzle2(parseMultiline("""
        #.###
        .##.#
        ##.##
        .#.#.
        .##.#
      """)),
      5
    )
    assertEquals(
      puzzle2(parseMultiline("""
        #######
        #######
        #######
        #######
        #######
        #######
        #######
      """)),
      196
    )

  test("puzzle2 processes input file"):
    println(s"puzzle2: ${puzzle2(parseMultiline(readInput()))}")
