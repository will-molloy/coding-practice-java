package com.willmolloy.geeksforgeeks.interviews.numbertheory;

import java.util.ArrayList;
import java.util.List;

/**
 * <a
 * href=https://www.geeksforgeeks.org/sieve-of-eratosthenes/>https://www.geeksforgeeks.org/sieve-of-eratosthenes/</a>.
 *
 * <p><a
 * href=https://www.geeksforgeeks.org/sieve-eratosthenes-0n-time-complexity/>https://www.geeksforgeeks.org/sieve-eratosthenes-0n-time-complexity/</a>
 *
 * <p>O(n) ? At least it is possible
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class SieveOfEratosthenes {

  List<Integer> sieve(int limit) {
    boolean[] marked = new boolean[limit + 1];
    List<Integer> primes = new ArrayList<>();

    boolean markedWithPrimesSoFar = true;
    while (markedWithPrimesSoFar) {
      int prime = 2;
      markedWithPrimesSoFar = false;
      for (int i = 0; i < marked.length; i++) {
        if (!marked[i] && isPrime(i)) {
          prime = i;
          primes.add(prime);
          break;
        }
      }
      for (int i = prime; i < marked.length; i += prime) { // Start from 2 ignoring 0 and 1
        if (!marked[i] && i % prime == 0) {
          marked[i] = true;
          markedWithPrimesSoFar = true;
        }
      }
    }
    return primes;
  }

  private boolean isPrime(int n) {
    if (n <= 1) {
      return false;
    }
    if (n <= 3) {
      return true;
    }
    for (int i = 3; i <= (int) Math.sqrt(n); i += 2) {
      if (n % i == 0) {
        return false;
      }
    }
    return true;
  }
}
