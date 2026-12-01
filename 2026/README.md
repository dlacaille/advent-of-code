![Logo of the Advent of Code, an ASCII christmas tree](https://aplwiki.com/images/0/0d/Advent_Of_Code_Logo.png)

# Introduction

This is my solution for the [Advent Of Code 2026](https://adventofcode.com/2026/about).

This year I wanted to learn a new language: [Scala](https://www.scala-lang.org/)

# About Scala

Scala is a statically typed language on the JVM that blends [Functional Programming](https://en.wikipedia.org/wiki/Functional_programming) with object-oriented programming.

It features strong type inference, immutable collections, pattern matching, case classes and a concise syntax (Scala 3 supports indentation-based syntax).

# File structure

Each solution is contained within a folder for the date, such as `day01/`, `day02/`, etc.

For simplicity's sake, the solution is named `Solution.scala` and only contains functions, so that it can be tested easily. This way I can quickly copy a day's folder to the next one to get started.

- `project.scala` holds the [Scala CLI](https://scala-cli.virtuslab.org/) directives (Scala version, dependencies, shared files).
- `test/SolutionSuite.scala` contains the [MUnit](https://scalameta.org/munit/) unit tests of all solution functions. The "processes input file" tests print the result of the puzzles without having to assert it.
- `common/Utils.scala` contains helpers shared between days.
- `input` is the puzzle input for the day (not committed).

# How to run

Install [Scala CLI](https://scala-cli.virtuslab.org/install), ex: with [Coursier](https://get-coursier.io/) or your package manager. It downloads the JVM and Scala compiler automatically on first run.

Then run the tests of a day with

```sh
$ cd day01
$ scala-cli test .
```

# Hot-reload

Scala CLI can watch the files and run the tests again every time the code changes.

```sh
$ cd day01
$ scala-cli test . --watch
```

To set up IDE support (ex: Metals in VS Code), run `scala-cli setup-ide .` in a day's folder.
