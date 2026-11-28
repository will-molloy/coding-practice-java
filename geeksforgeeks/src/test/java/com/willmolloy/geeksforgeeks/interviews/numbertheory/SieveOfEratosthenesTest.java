package com.willmolloy.geeksforgeeks.interviews.numbertheory;

import static com.google.common.truth.Truth.assertThat;

import org.junit.jupiter.api.Test;

/**
 * SieveOfEratosthenesTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class SieveOfEratosthenesTest {

  private final SieveOfEratosthenes sieve = new SieveOfEratosthenes();

  @Test
  void n10() {
    assertThat(sieve.sieve(10)).containsExactly(2, 3, 5, 7).inOrder();
  }

  @Test
  void n35() {
    assertThat(sieve.sieve(35)).containsExactly(2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31).inOrder();
  }

  @Test
  void n7InclusiveOfLastPrime() {
    assertThat(sieve.sieve(7)).containsExactly(2, 3, 5, 7).inOrder();
  }
}
