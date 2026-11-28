package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P42CodedTriangleNumbersTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P42CodedTriangleNumbersTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P42CodedTriangleNumbers.Java()),
        Arguments.of(new P42CodedTriangleNumbersScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void testSingleWord(P42CodedTriangleNumbers solution) {
    assertThat(solution.countTriangleWords("SKY")).isEqualTo(1L);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void test2000WordsTxtFile(P42CodedTriangleNumbers solution) throws IOException {
    BufferedReader reader =
        new BufferedReader(
            new FileReader(
                "src/test/resources/problem_042/p042_words.txt", Charset.defaultCharset()));
    String[] words = reader.lines().iterator().next().replaceAll("\"", "").split(",");
    reader.close();
    assertThat(solution.countTriangleWords(words)).isEqualTo(162L);
  }
}
