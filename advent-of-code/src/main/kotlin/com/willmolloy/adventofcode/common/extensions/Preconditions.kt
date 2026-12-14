package com.willmolloy.adventofcode.common.extensions

import com.willmolloy.adventofcode.common.grid.Grid

fun <GridT : Grid<*, *, *>> GridT.checkSquare(): GridT = also {
  check(height() == width()) { "grid not square" }
}
