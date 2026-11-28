package com.willmolloy.leetcode.problemset.algorithms.easy;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P38CountAndSayTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P38CountAndSayTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P38CountAndSay.Java()), Arguments.of(new P38CountAndSayScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void first(P38CountAndSay fun) {
    assertThat(fun.countAndSay(1)).isEqualTo("1");
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void second(P38CountAndSay fun) {
    assertThat(fun.countAndSay(2)).isEqualTo("11");
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void third(P38CountAndSay fun) {
    assertThat(fun.countAndSay(3)).isEqualTo("21");
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void fourth(P38CountAndSay fun) {
    assertThat(fun.countAndSay(4)).isEqualTo("1211");
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void fifth(P38CountAndSay fun) {
    assertThat(fun.countAndSay(5)).isEqualTo("111221");
  }
}
