package com.willmolloy.hackerrank.interviewpreparationkit.dictionarieshashmaps.easy

final class RansomNoteScala extends RansomNote {

  override def checkMagazine(magazine: Array[String], note: Array[String]): Boolean = {
    val countStrings = (s: Array[String]) => s.groupBy(identity).view.mapValues(_.length).toMap
    val magazineCounts = countStrings(magazine)
    val noteCounts = countStrings(note)
    note forall (word => magazineCounts.contains(word) && magazineCounts(word) >= noteCounts(word))
  }
}
