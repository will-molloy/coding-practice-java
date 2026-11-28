package com.willmolloy.leetcode.problemset.algorithms.medium;

import static com.google.common.truth.Truth.assertThat;

import org.junit.jupiter.api.Test;

/**
 * P866PrimePalindromeTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class P866PrimePalindromeTest {

  private final P866PrimePalindrome fun = new P866PrimePalindrome();

  @Test
  void oneIsNotPrime() {
    assertThat(fun.primePalindrome(1)).isEqualTo(2);
  }

  @Test
  void twoIsPrime() {
    assertThat(fun.primePalindrome(2)).isEqualTo(2);
  }

  @Test
  void singleDigit() {
    assertThat(fun.primePalindrome(6)).isEqualTo(7);
  }

  @Test
  void eleven() {
    assertThat(fun.primePalindrome(8)).isEqualTo(11);
  }

  @Test
  void threeDigits() {
    assertThat(fun.primePalindrome(13)).isEqualTo(101);
  }

  @Test
  void fiveDigits() {
    assertThat(fun.primePalindrome(999)).isEqualTo(10301);
  }

  @Test
  void nineDigits() {
    assertThat(fun.primePalindrome(51633903)).isEqualTo(100030001);
  }
}
