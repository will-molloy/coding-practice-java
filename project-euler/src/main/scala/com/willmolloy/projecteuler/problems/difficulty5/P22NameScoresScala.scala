package com.willmolloy.projecteuler.problems.difficulty5

import scala.jdk.CollectionConverters.*

/**
 * Using names.txt (right click and 'Save Link/Target As...'), a 46K text file containing over
 * five-thousand first names, begin by sorting it into alphabetical order. Then working out the
 * alphabetical value for each name, multiply this value by its alphabetical position in the list to
 * obtain a name score.
 *
 * For example, when the list is sorted into alphabetical order, COLIN, which is worth 3 + 15 + 12 +
 * 9 + 14 = 53, is the 938th name in the list.
 *
 * So, COLIN would obtain a score of 938 × 53 = 49714. What is the total of all the name scores in
 * the file?
 */
final class P22NameScoresScala extends P22NameScores {

  override def apply(names: java.util.List[String]): Int = nameScores(names.asScala.toSeq)

  private def nameScores(names: Seq[String]): Int = names.sorted.zipWithIndex.map {
    case (name, i) => score(name) * (i + 1)
  }.sum

  def score(name: String): Int = name.toUpperCase.map(_ - 'A' + 1).sum
}
