package com.willmolloy.hackerrank.interviewpreparationkit.stacksqueues.medium;

import static com.google.common.truth.Truth.assertThat;

import com.willmolloy.hackerrank.interviewpreparationkit.stacksqueues.medium.QueuesATaleOfTwoStacks.MyQueue;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import scala.jdk.javaapi.CollectionConverters;

/**
 * QueuesATaleOfTwoStacksTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class QueuesATaleOfTwoStacksTest {

  // TODO more than 1 test

  @Test
  void sample1() {
    MyQueue<Integer> queue = new MyQueue<>();
    queue.enqueue(35);
    queue.enqueue(15);
    assertThat(queue.peek()).isEqualTo(35);
    assertThat(queue.dequeue()).isEqualTo(35);
    assertThat(queue.peek()).isEqualTo(15);
    assertThat(queue.dequeue()).isEqualTo(15);
  }

  @Test
  void scalaSample1() {
    QueuesATaleOfTwoStacksScala<Integer> queue = new QueuesATaleOfTwoStacksScala<>();
    queue.enqueue(35);
    queue.enqueue(15);
    assertThat(queue.peek()).isEqualTo(35);
    assertThat(queue.dequeue()).isEqualTo(35);
    assertThat(queue.peek()).isEqualTo(15);
    assertThat(queue.dequeue()).isEqualTo(15);
  }

  @ParameterizedTest
  @MethodSource
  void scalaSolve(List<String> queries, String[] expected) {
    assertThat(QueuesATaleOfTwoStacksScala.solve(CollectionConverters.asScala(queries.iterator())))
        .isEqualTo(expected);
  }

  static Stream<Arguments> scalaSolve() {
    return Stream.of(
        Arguments.of(
            List.of("1 42", "2", "1 14", "3", "1 28", "3", "1 60", "1 78", "2", "2"),
            new String[] {"14", "14"}),
        Arguments.of(
            List.of("1 76", "1 33", "2", "1 23", "1 97", "1 21", "3", "3", "1 74", "3"),
            new String[] {"33", "33", "33"}));
  }
}
