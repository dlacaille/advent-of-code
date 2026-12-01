![Logo of the Advent of Code, an ASCII christmas tree](https://aplwiki.com/images/0/0d/Advent_Of_Code_Logo.png)

# Advent of Code

My solutions for [Advent of Code](https://adventofcode.com/), a yearly series of programming puzzles released every December.

Each year I use it as an excuse to learn a new language or level-up my skills as a developer.

# Folder structure

Each year has its own folder with its own README explaining how to run it:

| Year                   | Language                             |
| ---------------------- | ------------------------------------ |
| [2025](2025/README.md) | [Haskell](https://www.haskell.org/)  |
| [2026](2026/README.md) | [Scala](https://www.scala-lang.org/) |

Inside a year, each puzzle is in a folder for the day, such as `day01/`, `day02/`, etc. Code shared between days lives in `common/`.

```
advent-of-code/
├── 2025/
│   ├── common/
│   ├── day01/
│   └── ...
└── 2026/
    ├── common/
    ├── day01/
    └── ...
```

Puzzle inputs are saved as `input` in each day's folder and are not committed, as [requested by Advent of Code](https://adventofcode.com/about#faq_copying).
