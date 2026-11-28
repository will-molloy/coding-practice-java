package com.willmolloy.projecteuler.problems.difficulty5;

import static com.google.common.truth.Truth.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * P22NameScoresTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P22NameScoresTest {

  static Stream<Arguments> solutions() {
    return Stream.of(
        Arguments.of(new P22NameScores.Java()), Arguments.of(new P22NameScoresScala()));
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void singleName(P22NameScores nameScores) {
    assertThat(nameScores.apply(List.of("COLIN"))).isEqualTo(53);
  }

  @ParameterizedTest
  @MethodSource("solutions")
  void fromP022NamesTxtFile(P22NameScores nameScores) throws IOException {
    List<String> names =
        Arrays.stream(
                Files.lines(Path.of("src/test/resources/problem_022/p022_names.txt"))
                    .collect(Collectors.joining())
                    // remove escape characters
                    .replace("\"", "")
                    // remove carriage returns
                    .replace("\r", "")
                    .split(","))
            .toList();
    assertThat(nameScores.apply(names)).isEqualTo(871_198_282);
  }
}
