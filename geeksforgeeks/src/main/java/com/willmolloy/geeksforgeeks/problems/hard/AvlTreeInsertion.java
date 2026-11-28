package com.willmolloy.geeksforgeeks.problems.hard;

/**
 * <a
 * href=https://www.geeksforgeeks.org/avl-tree-set-1-insertion/>https://www.geeksforgeeks.org/avl-tree-set-1-insertion/</a>.
 *
 * <p><a
 * href=https://practice.geeksforgeeks.org/problems/avl-tree-insertion/1>https://practice.geeksforgeeks.org/problems/avl-tree-insertion/1</a>
 *
 * @author <a href=https://willmolloy.com>Will Molloy</a>
 */
final class AvlTreeInsertion {

  private Node leftRotate(Node x) {
    Node y = x.right;
    Node t2 = y.left;

    y.left = x;
    x.right = t2;

    x.height = Math.max(height(x.left), height(x.right)) + 1;
    y.height = Math.max(height(y.left), height(y.right)) + 1;

    return y; // new root
  }

  private Node rightRotate(Node y) {
    Node x = y.left;
    Node t2 = x.right;

    x.right = y;
    y.left = t2;

    y.height = Math.max(height(y.left), height(y.right)) + 1;
    x.height = Math.max(height(x.left), height(x.right)) + 1;

    return x; // new root
  }

  Node insertToAvl(Node node, int data) {
    // Normal insertion
    if (node == null) {
      return new Node(data);
    }
    insert(node, data);

    // Update heights
    int leftHeight = height(node.left);
    int rightHeight = height(node.right);
    node.height = 1 + Math.max(leftHeight, rightHeight);

    // Check balance, if unbalanced 4 cases
    int balance = leftHeight - rightHeight;

    // Left left case
    if (balance > 1 && data < node.left.data) {
      return rightRotate(node);
    }

    // Right right case
    if (balance < -1 && data > node.right.data) {
      return leftRotate(node);
    }

    // Left right case
    if (balance > 1 && data > node.left.data) {
      node.left = leftRotate(node.left);
      return rightRotate(node);
    }

    // Right left case
    if (balance < -1 && data < node.right.data) {
      node.right = rightRotate(node.right);
      return leftRotate(node);
    }

    // No balance issue return (unchanged) node pointer
    return node;
  }

  private Node insert(Node node, int data) {
    if (node == null) {
      return new Node(data);
    }
    if (data < node.data) {
      node.left = insert(node.left, data);
    } else {
      node.right = insert(node.right, data);
    }
    return node;
  }

  private int height(Node node) {
    if (node == null) {
      return 0;
    }
    return node.height;
  }

  /** AVL tree node. */
  final class Node {
    final int data;
    int height;
    Node left;
    Node right;

    Node(int data) {
      this.data = data;
      this.height = 0;
      this.left = null;
      this.right = null;
    }
  }
}
