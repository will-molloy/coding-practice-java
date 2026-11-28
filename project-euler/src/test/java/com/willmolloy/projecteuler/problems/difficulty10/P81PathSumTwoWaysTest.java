package com.willmolloy.projecteuler.problems.difficulty10;

import static com.google.common.truth.Truth.assertThat;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P81PathSumTwoWaysTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
public final class P81PathSumTwoWaysTest {

  private static final int[][] MATRIX_5X5 = {
    {131, 673, 234, 103, 18},
    {201, 96, 342, 965, 150},
    {630, 803, 746, 422, 111},
    {537, 699, 497, 121, 956},
    {805, 732, 524, 37, 331}
  };

  private static final int[][] MATRIX_80X80;

  static {
    int[][] temp = null;
    try {
      temp =
          Files.lines(Path.of("src/test/resources/problem_081_082_083/p081_matrix.txt"))
              .map(line -> Arrays.stream(line.split(",")).mapToInt(Integer::valueOf).toArray())
              .toArray(int[][]::new);
    } catch (IOException e) {
      throw new UncheckedIOException(e);
    } finally {
      MATRIX_80X80 = temp;
    }
  }

  public static int[][] get5x5Matrix() {
    return deepCopy(MATRIX_5X5);
  }

  public static int[][] get80x80Matrix() {
    return deepCopy(MATRIX_80X80);
  }

  private static int[][] deepCopy(int[][] array) {
    return Arrays.stream(array).map(row -> row.clone()).toArray(i -> array.clone());
  }

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P81PathSumTwoWays.Java()), Arguments.of(new P81PathSumTwoWaysScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void test5x5Matrix(P81PathSumTwoWays solution) {
    assertThat(solution.shortestPath(get5x5Matrix())).isEqualTo(2427);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void test80x80Matrix(P81PathSumTwoWays solution) {
    assertThat(solution.shortestPath(get80x80Matrix())).isEqualTo(427_337);
  }
}
