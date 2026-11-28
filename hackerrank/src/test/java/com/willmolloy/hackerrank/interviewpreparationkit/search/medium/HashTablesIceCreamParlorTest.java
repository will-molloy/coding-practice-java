package com.willmolloy.hackerrank.interviewpreparationkit.search.medium;

import static com.google.common.truth.Truth.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import scala.Option;

/**
 * HashTablesIceCreamParlorTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class HashTablesIceCreamParlorTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new HashTablesIceCreamParlor.Java()),
        Arguments.of(new HashTablesIceCreamParlorScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example1(HashTablesIceCreamParlor solution) {
    assertThat(solution.whatFlavors(new int[] {1, 4, 5, 3, 2}, 4))
        .asList()
        .containsExactly(1, 4)
        .inOrder();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example2(HashTablesIceCreamParlor solution) {
    assertThat(solution.whatFlavors(new int[] {2, 2, 4, 3}, 4))
        .asList()
        .containsExactly(1, 2)
        .inOrder();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example3(HashTablesIceCreamParlor solution) {
    assertThat(solution.whatFlavors(new int[] {1, 2, 3, 5, 6}, 5))
        .asList()
        .containsExactly(2, 3)
        .inOrder();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void example4(HashTablesIceCreamParlor solution) {
    assertThat(solution.whatFlavors(new int[] {1, 2, 3, 5, 6}, 5))
        .asList()
        .containsExactly(2, 3)
        .inOrder();
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void emptyResult(HashTablesIceCreamParlor solution) {
    assertThat(solution.whatFlavors(new int[] {1, 2, 3, 5, 6}, 0)).isEmpty();
  }

  @Test
  void scalaStringResult() {
    assertThat(new HashTablesIceCreamParlorScala().whatFlavorsString(new int[] {1, 4, 5, 3, 2}, 4))
        .isEqualTo(Option.apply("1 4"));
  }
}
