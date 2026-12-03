package com.willmolloy.adventofcode.common.grid

/**
 * 3D point.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
@JvmRecord
data class Point3(val x: Long, val y: Long, val z: Long) {

  constructor(x: Int, y: Int, z: Int) : this(x.toLong(), y.toLong(), z.toLong())

  constructor(x: String, y: String, z: String) : this(x.toLong(), y.toLong(), z.toLong())

  fun dist(p: Point3): Long {
    val dx = p.x - x
    val dy = p.y - y
    val dz = p.z - z
    // Excluding sqrt to avoid double conversion
    return dx * dx + dy * dy + dz * dz
  }
}
