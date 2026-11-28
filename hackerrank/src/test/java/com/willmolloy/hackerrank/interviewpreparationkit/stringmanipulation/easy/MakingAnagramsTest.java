package com.willmolloy.hackerrank.interviewpreparationkit.stringmanipulation.easy;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * MakingAnagramsTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class MakingAnagramsTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new MakingAnagrams.Java()), Arguments.of(new MakingAnagramsScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void remove4(MakingAnagrams solution) {
    assertThat(solution.makeAnagram("abc", "cde")).isEqualTo(4);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void removeNone(MakingAnagrams solution) {
    assertThat(solution.makeAnagram("ababa", "baaba")).isEqualTo(0);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void removeAll(MakingAnagrams solution) {
    assertThat(solution.makeAnagram("xxxyyyzzz", "aaabbbccc")).isEqualTo(18);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void remove30(MakingAnagrams solution) {
    assertThat(solution.makeAnagram("fcrxzwscanmligyxyvym", "jxwtrhvujlmrpdoqbisbwhmgpmeoke"))
        .isEqualTo(30);
  }
}
