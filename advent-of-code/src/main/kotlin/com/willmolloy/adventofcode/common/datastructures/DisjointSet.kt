package com.willmolloy.adventofcode.common.datastructures

/**
 * Disjoint Set (Union Find) data structure.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
class DisjointSet private constructor(private val parent: IntArray, private val size: IntArray) {

  constructor(numNodes: Int) : this(IntArray(numNodes) { it }, IntArray(numNodes) { 1 })

  /** Returns the size of the set that [node] belongs to. */
  fun size(node: Int) = size[find(node)]

  /** Returns the size of each set. */
  fun setSizes(): List<Int> = size.filter { it > 0 }

  /**
   * Unions the sets that [src] and [dst] belong to.
   *
   * @return `true` if the sets were combined, `false` if they were already the same set.
   */
  fun union(src: Int, dst: Int): Boolean {
    val srcSet = find(src)
    val dstSet = find(dst)

    if (srcSet == dstSet) {
      return false
    }

    parent[dstSet] = srcSet
    size[srcSet] += size[dstSet]
    size[dstSet] = 0

    return true
  }

  /**
   * Finds the set that [node] belongs to.
   *
   * @return the root (representative) node of the set that [node] belongs to.
   */
  fun find(node: Int): Int {
    if (parent[node] != node) {
      // two-pass path-compression
      parent[node] = find(parent[node])
    }
    return parent[node]
  }

  override fun toString(): String = parent.indices.groupBy { find(it) }.values.toList().toString()
}
