package com.willmolloy.leetcode.problemset.algorithms.medium;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P6ZigZagConversionTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P6ZigZagConversionTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P6ZigZagConversion.Java()), Arguments.of(new P6ZigZagConversionScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example1OddNumRows(P6ZigZagConversion function) {
    assertThat(function.convert("PAYPALISHIRING", 3)).isEqualTo("PAHNAPLSIIGYIR");
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example2EvenNumRows(P6ZigZagConversion function) {
    assertThat(function.convert("PAYPALISHIRING", 4)).isEqualTo("PINALSIGYAHRPI");
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void singleRow(P6ZigZagConversion function) {
    assertThat(function.convert("hello", 1)).isEqualTo("hello");
    assertThat(function.convert("AB", 1)).isEqualTo("AB");
  }
}
