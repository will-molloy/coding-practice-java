package com.willmolloy.leetcode.problemset.algorithms.medium

import scala.collection.mutable

/**
 * Created by Will on 29/01/2019
 *
 * Description: Determine if a 9x9 Sudoku board is valid.
 *
 * Runtime: O(1) (Always same size board)
 *
 * External links: https://leetcode.com/problems/valid-sudoku/
 */
final class P36ValidSudokuScala extends P36ValidSudoku {

  override def isValidSudoku(board: Array[Array[Char]]): Boolean =
    isValidRows(board) && isValidCols(board) && isValidSubBoxes(board)

  // .transpose = Cheating ??
  def isValidCols(board: Array[Array[Char]]): Boolean = isValidRows(board.transpose)

  def isValidRows(board: Array[Array[Char]]): Boolean =
    !board.exists(row => containsDuplicate(row.filter(_.isDigit)))

  def isValidSubBoxes(board: Array[Array[Char]]): Boolean = {
    !(0 until 3).exists(xMultiplier => {
      val sliceFrom = xMultiplier * 3
      val sliceUntil = sliceFrom + 3

      (0 until 3).exists(yMultiplier => {
        val subBox =
          board(yMultiplier * 3).slice(sliceFrom, sliceUntil) ++
            board(yMultiplier * 3 + 1).slice(sliceFrom, sliceUntil) ++
            board(yMultiplier * 3 + 2).slice(sliceFrom, sliceUntil)

        containsDuplicate(subBox.filter(_.isDigit))
      })
    })
  }

  private def containsDuplicate[T](a: Array[T]): Boolean = {
    val set = new mutable.HashSet[T]()
    !a.forall(set.add)
  }
}
