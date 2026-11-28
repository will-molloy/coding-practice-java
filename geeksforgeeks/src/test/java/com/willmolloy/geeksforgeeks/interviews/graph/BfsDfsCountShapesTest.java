package com.willmolloy.geeksforgeeks.interviews.graph;

import static com.google.common.truth.Truth.assertThat;

import org.junit.jupiter.api.Test;

/**
 * BfsDfsCountShapesTest.
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class BfsDfsCountShapesTest {

  private final BfsDfsCountShapes countShapes = new BfsDfsCountShapes();

  @Test
  void bfsOneShape() {
    assertThat(countShapes.countShapesBfs(new String[] {"OOOXOOO", "OXXXXXO", "OXOOOXO"}))
        .isEqualTo(1);
  }

  @Test
  void bfsTwoShapes() {
    assertThat(countShapes.countShapesBfs(new String[] {"XXX", "OOO", "XXX"})).isEqualTo(2);
  }

  @Test
  void bfsNoShapes() {
    assertThat(countShapes.countShapesBfs(new String[] {"OOO", "OOO", "OOO"})).isEqualTo(0);
  }

  @Test
  void bfsFourShapesIgnoreDiagonals() {
    assertThat(countShapes.countShapesBfs(new String[] {"OXOX", "XOOX", "OXXO"})).isEqualTo(4);
  }

  @Test
  void dfsOneShape() {
    assertThat(countShapes.countShapesDfs(new String[] {"OOOXOOO", "OXXXXXO", "OXOOOXO"}))
        .isEqualTo(1);
  }

  @Test
  void dfsTwoShapes() {
    assertThat(countShapes.countShapesDfs(new String[] {"XXX", "OOO", "XXX"})).isEqualTo(2);
  }

  @Test
  void dfsNoShapes() {
    assertThat(countShapes.countShapesDfs(new String[] {"OOO", "OOO", "OOO"})).isEqualTo(0);
  }

  @Test
  void dfsFourShapesIgnoreDiagonals() {
    assertThat(countShapes.countShapesDfs(new String[] {"OXOX", "XOOX", "OXXO"})).isEqualTo(4);
  }
}
