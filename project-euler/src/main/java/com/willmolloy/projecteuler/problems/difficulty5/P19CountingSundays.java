package com.willmolloy.projecteuler.problems.difficulty5;

import com.google.common.base.Preconditions;
import java.time.DayOfWeek;
import java.time.LocalDateTime;

/**
 * <a href=https://projecteuler.net/problem=19>https://projecteuler.net/problem=19</a>.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
interface P19CountingSundays {

  int onFirstOfMonth(LocalDateTime from, LocalDateTime to);

  /**
   * Java solution.
   *
   * <p>Runtime: O(n)
   */
  final class Java implements P19CountingSundays {

    @Override
    public int onFirstOfMonth(LocalDateTime from, LocalDateTime to) {
      Preconditions.checkArgument(from.getDayOfMonth() == 1);
      if (from.isAfter(to)) {
        return 0;
      }

      final int count;
      if (from.getDayOfWeek() == DayOfWeek.SUNDAY) {
        count = 1;
      } else {
        count = 0;
      }
      return count + onFirstOfMonth(from.plusMonths(1), to);
    }
  }
}
