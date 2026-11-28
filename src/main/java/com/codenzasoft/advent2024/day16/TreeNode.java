package com.codenzasoft.advent2024.day16;

import java.util.ArrayList;
import java.util.List;

public class TreeNode<T> {

  private final T data;
  private final List<TreeNode<T>> children = new ArrayList<>();
  private boolean hasExit = false;
  private final int depth;

  public TreeNode(final T data, int depth) {
    this.data = data;
    this.depth = depth;
  }

  public T getData() {
    return data;
  }

  public int getDepth() {
    return depth;
  }

  public List<TreeNode<T>> getChildren() {
    return children;
  }

  public TreeNode<T> addChild(final T data) {
    final TreeNode<T> child = new TreeNode<>(data, depth + 1);
    children.add(child);
    return child;
  }

  public void addExistingChild(final TreeNode<T> child) {
    children.add(child);
  }

  public boolean hasExit() {
    return hasExit;
  }

  public void setHasExit(final boolean hasExit) {
    this.hasExit = hasExit;
  }
}
