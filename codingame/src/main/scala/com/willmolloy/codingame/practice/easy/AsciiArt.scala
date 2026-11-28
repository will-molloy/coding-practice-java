package com.willmolloy.codingame.practice.easy

/**
 * [[https://www.codingame.com/training/easy/ascii-art]].
 */
object AsciiArt {

  def apply(inputLines: Seq[String], width: Int, text: String): String = {
    val asciiLetters = inputLines.map(_.grouped(width).toList).transpose
    text.map(c => asciiLetters(indexFor(c))).transpose.map(_.mkString).mkString("\n")
  }

  private def indexFor(c: Char): Int = if (c.isLetter) {
    c.toLower - 'a'
  } else {
    26
  }
}
