package com.willmolloy.hackerrank.interviewpreparationkit.graphs.hard

import scala.collection.mutable

final class BfsShortestReachInAGraphScala extends BfsShortestReachInAGraph {

  private val EDGE_COST = 6

  override def bfsAdjList(graph: Array[Array[Int]], source: Int): Array[Int] = {
    val costs = Array.fill(graph.length)(-1)
    costs(source) = 0
    val queue = mutable.Queue(source)
    while (queue.nonEmpty) {
      val node = queue.dequeue()
      graph(node)
        .filter(costs(_) == -1) // not visited
        .foreach(adjNode => {
          costs(adjNode) = costs(node) + 1
          queue += adjNode
        })
    }
    costs.zipWithIndex
      .filter { case (_, i) => i != source }
      .map { case (cost, _) =>
        if (cost != -1) {
          cost * EDGE_COST
        } else {
          -1
        }
      }
  }

  override def bfsAdjMatrix(graph: Array[Array[Int]], source: Int): Array[Int] = {
    val costs = Array.fill(graph.length)(-1)
    costs(source) = 0
    val queue = mutable.Queue(source)
    while (queue.nonEmpty) {
      val node = queue.dequeue()
      graph(node).zipWithIndex
        .filter { case (cost, adjNode) =>
          cost > 0 && costs(adjNode) == -1
        } // reachable and not visited
        .foreach { case (cost, adjNode) =>
          costs(adjNode) = costs(node) + cost
          queue += adjNode
        }
    }
    costs.zipWithIndex
      .filter { case (_, i) => i != source }
      .map { case (cost, _) =>
        if (cost != -1) {
          cost * EDGE_COST
        } else {
          -1
        }
      }
  }
}
