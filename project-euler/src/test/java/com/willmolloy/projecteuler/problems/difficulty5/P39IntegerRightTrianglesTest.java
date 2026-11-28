package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P39IntegerRightTrianglesTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P39IntegerRightTrianglesTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P39IntegerRightTriangles.Java()),
        Arguments.of(new P39IntegerRightTrianglesScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void perimeterBelow1000WithMaxNumberOfSolutions(P39IntegerRightTriangles solution) {
    assertThat(solution.perimeterWithMaxNumberOfSolutions(1000)).isEqualTo(840);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void numberOfSolutionsForPerimeterOf120(P39IntegerRightTriangles solution) {
    assertThat(solution.numberOfSolutions(120)).isEqualTo(3);
  }
}
