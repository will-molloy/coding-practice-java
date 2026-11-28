package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P4LargestPalindromeProductTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P4LargestPalindromeProductTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P4LargestPalindromeProduct.Java()),
        Arguments.of(new P4LargestPalindromeProductScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void largestPalindromeProduct(P4LargestPalindromeProduct solution) {
    assertThat(solution.apply(2)).isEqualTo(9_009L);
    assertThat(solution.apply(3)).isEqualTo(906_609L);
  }
}
