package com.willmolloy.leetcode.problemset.algorithms.medium

import scala.collection.mutable
import scala.jdk.CollectionConverters.*

final class P554BrickWallScala extends P554BrickWall {

  override def leastBricks(wall: java.util.List[java.util.List[Integer]]): Int =
    apply(wall.asScala.map(_.asScala.map(_.intValue).toSeq).toSeq)

  private def apply(wall: Seq[Seq[Int]]): Int = {
    val map = mutable.Map[Int, Int]()

    wall.foreach(row => {
      var dist = 0
      (0 until row.size - 1) foreach (i => {
        dist += row(i)
        map.update(dist, map.getOrElse(dist, 0) + 1)
      })
    })

    // Want least bricks crossed: size - path with most bricks missed
    wall.size - (if (map.values.isEmpty) {
                   0
                 } else {
                   map.values.max
                 })
  }
}
