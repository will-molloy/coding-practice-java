package com.willmolloy.leetcode.problemset.algorithms.easy;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P67AddBinaryTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P67AddBinaryTest {

  static Stream<Arguments> solutions() {
    return Stream.of(Arguments.of(new P67AddBinary.Java()), Arguments.of(new P67AddBinaryScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example1(P67AddBinary func) {
    assertThat(func.addBinary("11", "1")).isEqualTo("100");
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example2(P67AddBinary func) {
    assertThat(func.addBinary("1010", "1011")).isEqualTo("10101");
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void onePlusOne(P67AddBinary func) {
    assertThat(func.addBinary("1", "1")).isEqualTo("10");
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void zeroPlusZero(P67AddBinary func) {
    assertThat(func.addBinary("0", "0")).isEqualTo("0");
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void zeroPlusOne(P67AddBinary func) {
    assertThat(func.addBinary("0", "1")).isEqualTo("1");
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void sameSizeWithCarry(P67AddBinary func) {
    assertThat(func.addBinary("100", "111")).isEqualTo("1011");
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void differentSizeBy2(P67AddBinary func) {
    assertThat(func.addBinary("100", "110010")).isEqualTo("110110");
  }
}
