package algo.randomized;

import java.util.Random;

public class SkipList {
  private static final int MAX_LEVEL = 16;
  private static final double PROBABILITY = 0.5;

  private final Node head = new Node(Integer.MIN_VALUE, MAX_LEVEL);
  private final Random random = new Random(42);
  private int level = 1;

  public boolean search(int target) {
    Node current = head;
    for (int i = level - 1; i >= 0; i--) {
      while (current.next[i] != null && current.next[i].value < target) {
        current = current.next[i];
      }
    }
    current = current.next[0];
    return current != null && current.value == target;
  }

  public void add(int num) {
    Node[] update = new Node[MAX_LEVEL];
    Node current = head;
    for (int i = level - 1; i >= 0; i--) {
      while (current.next[i] != null && current.next[i].value < num) {
        current = current.next[i];
      }
      update[i] = current;
    }
    int newLevel = randomLevel();
    if (newLevel > level) {
      for (int i = level; i < newLevel; i++) {
        update[i] = head;
      }
      level = newLevel;
    }
    Node node = new Node(num, newLevel);
    for (int i = 0; i < newLevel; i++) {
      node.next[i] = update[i].next[i];
      update[i].next[i] = node;
    }
  }

  public boolean erase(int num) {
    Node[] update = new Node[MAX_LEVEL];
    Node current = head;
    for (int i = level - 1; i >= 0; i--) {
      while (current.next[i] != null && current.next[i].value < num) {
        current = current.next[i];
      }
      update[i] = current;
    }
    Node target = current.next[0];
    if (target == null || target.value != num) {
      return false;
    }
    for (int i = 0; i < level; i++) {
      if (update[i].next[i] != target) {
        continue;
      }
      update[i].next[i] = target.next[i];
    }
    while (level > 1 && head.next[level - 1] == null) {
      level--;
    }
    return true;
  }

  private int randomLevel() {
    int newLevel = 1;
    while (newLevel < MAX_LEVEL && random.nextDouble() < PROBABILITY) {
      newLevel++;
    }
    return newLevel;
  }

  private static final class Node {
    private final int value;
    private final Node[] next;

    private Node(int value, int level) {
      this.value = value;
      this.next = new Node[level];
    }
  }
}
