package com.willmolloy.hackerrank.interviewpreparationkit.search.medium

import scala.collection.mutable
import scala.util.boundary
import scala.util.boundary.break

final class HashTablesIceCreamParlorScala extends HashTablesIceCreamParlor {

  override def whatFlavors(costs: Array[Int], money: Int): Array[Int] =
    whatFlavorsString(costs, money).map(_.split(" ").map(_.toInt)).getOrElse(Array.empty)

  def whatFlavorsString(costs: Array[Int], money: Int): Option[String] = boundary {
    val map = mutable.Map[Int, Int]()
    costs.zipWithIndex.foreach { case (cost, i) =>
      if (map.contains(cost)) {
        break(Some(s"${map(cost)} ${i + 1}"))
      }
      map(money - cost) = i + 1
    }
    None
  }
}
