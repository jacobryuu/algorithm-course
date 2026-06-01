package algo.stackqueue;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NoSuchElementException;
import java.util.TreeMap;

/** Template and reference solutions for stack design exercises. */
public class StackDesign {

  /**
   * Validates balanced parentheses and brackets.
   *
   * @param s input string
   * @return {@code true} when valid
   */
  public boolean isValid(String s) {
    throw new UnsupportedOperationException("実装してください");
  }

  /**
   * Decodes bracketed repetition strings such as {@code 3[a2[c]]}.
   *
   * @param s encoded string
   * @return decoded string
   */
  public String decodeString(String s) {
    throw new UnsupportedOperationException("実装してください");
  }

  /** Template for a stack that can return the minimum element in constant time. */
  public static class MinStack {
    /**
     * Pushes a value.
     *
     * @param value value to push
     */
    public void push(int value) {
      throw new UnsupportedOperationException("実装してください");
    }

    /**
     * Pops and returns the top value.
     *
     * @return popped value
     */
    public int pop() {
      throw new UnsupportedOperationException("実装してください");
    }

    /**
     * Reads the top value.
     *
     * @return top value
     */
    public int top() {
      throw new UnsupportedOperationException("実装してください");
    }

    /**
     * Reads the current minimum value.
     *
     * @return minimum value
     */
    public int getMin() {
      throw new UnsupportedOperationException("実装してください");
    }
  }

  /** Template for a stack that can remove the maximum element. */
  public static class MaxStack {
    /**
     * Pushes a value.
     *
     * @param value value to push
     */
    public void push(int value) {
      throw new UnsupportedOperationException("実装してください");
    }

    /**
     * Pops and returns the top value.
     *
     * @return popped value
     */
    public int pop() {
      throw new UnsupportedOperationException("実装してください");
    }

    /**
     * Reads the top value.
     *
     * @return top value
     */
    public int top() {
      throw new UnsupportedOperationException("実装してください");
    }

    /**
     * Reads the current maximum value.
     *
     * @return maximum value
     */
    public int peekMax() {
      throw new UnsupportedOperationException("実装してください");
    }

    /**
     * Removes and returns the most recently added maximum value.
     *
     * @return removed maximum value
     */
    public int popMax() {
      throw new UnsupportedOperationException("実装してください");
    }
  }

  /** Working implementation of bracket and string stack exercises. */
  public static class Solution extends StackDesign {
    @Override
    public boolean isValid(String s) {
      if (s == null || s.isEmpty()) {
        return true;
      }

      Deque<Character> stack = new ArrayDeque<>();
      for (char ch : s.toCharArray()) {
        if (ch == '(' || ch == '[' || ch == '{') {
          stack.push(ch);
          continue;
        }

        if (stack.isEmpty()) {
          return false;
        }

        char open = stack.pop();
        if ((ch == ')' && open != '(')
            || (ch == ']' && open != '[')
            || (ch == '}' && open != '{')) {
          return false;
        }
      }
      return stack.isEmpty();
    }

    @Override
    public String decodeString(String s) {
      if (s == null || s.isEmpty()) {
        return "";
      }

      Deque<Integer> counts = new ArrayDeque<>();
      Deque<StringBuilder> builders = new ArrayDeque<>();
      builders.push(new StringBuilder());

      int number = 0;
      for (char ch : s.toCharArray()) {
        if (Character.isDigit(ch)) {
          number = number * 10 + (ch - '0');
        } else if (ch == '[') {
          counts.push(number);
          builders.push(new StringBuilder());
          number = 0;
        } else if (ch == ']') {
          int repeat = counts.pop();
          String segment = builders.pop().toString();
          builders.peek().append(segment.repeat(repeat));
        } else {
          builders.peek().append(ch);
        }
      }
      return builders.pop().toString();
    }
  }

  /** Working implementation of {@link MinStack}. */
  public static class MinStackSolution extends MinStack {
    private final Deque<Integer> values = new ArrayDeque<>();
    private final Deque<Integer> minimums = new ArrayDeque<>();

    @Override
    public void push(int value) {
      values.push(value);
      if (minimums.isEmpty()) {
        minimums.push(value);
      } else {
        minimums.push(Math.min(value, minimums.peek()));
      }
    }

    @Override
    public int pop() {
      ensureNotEmpty(values);
      minimums.pop();
      return values.pop();
    }

    @Override
    public int top() {
      ensureNotEmpty(values);
      return values.peek();
    }

    @Override
    public int getMin() {
      ensureNotEmpty(minimums);
      return minimums.peek();
    }
  }

  /** Working implementation of {@link MaxStack}. */
  public static class MaxStackSolution extends MaxStack {
    private final DoublyLinkedList list = new DoublyLinkedList();
    private final TreeMap<Integer, Deque<Node>> nodesByValue = new TreeMap<>();

    @Override
    public void push(int value) {
      Node node = list.addLast(value);
      nodesByValue.computeIfAbsent(value, ignored -> new ArrayDeque<>()).push(node);
    }

    @Override
    public int pop() {
      ensureNotEmpty(list.tail.prev != list.head);
      Node node = list.removeLast();
      removeFromIndex(node);
      return node.value;
    }

    @Override
    public int top() {
      ensureNotEmpty(list.tail.prev != list.head);
      return list.tail.prev.value;
    }

    @Override
    public int peekMax() {
      ensureNotEmpty(!nodesByValue.isEmpty());
      return nodesByValue.lastKey();
    }

    @Override
    public int popMax() {
      ensureNotEmpty(!nodesByValue.isEmpty());
      int maxValue = nodesByValue.lastKey();
      Deque<Node> nodes = nodesByValue.get(maxValue);
      Node node = nodes.pop();
      list.unlink(node);
      if (nodes.isEmpty()) {
        nodesByValue.remove(maxValue);
      }
      return maxValue;
    }

    private void removeFromIndex(Node node) {
      Deque<Node> nodes = nodesByValue.get(node.value);
      nodes.pop();
      if (nodes.isEmpty()) {
        nodesByValue.remove(node.value);
      }
    }
  }

  private static void ensureNotEmpty(Deque<?> deque) {
    ensureNotEmpty(!deque.isEmpty());
  }

  private static void ensureNotEmpty(boolean condition) {
    if (!condition) {
      throw new NoSuchElementException("stack is empty");
    }
  }

  private static final class Node {
    private final int value;
    private Node prev;
    private Node next;

    private Node(int value) {
      this.value = value;
    }
  }

  private static final class DoublyLinkedList {
    private final Node head = new Node(0);
    private final Node tail = new Node(0);

    private DoublyLinkedList() {
      head.next = tail;
      tail.prev = head;
    }

    private Node addLast(int value) {
      Node node = new Node(value);
      node.prev = tail.prev;
      node.next = tail;
      tail.prev.next = node;
      tail.prev = node;
      return node;
    }

    private Node removeLast() {
      Node node = tail.prev;
      unlink(node);
      return node;
    }

    private void unlink(Node node) {
      node.prev.next = node.next;
      node.next.prev = node.prev;
    }
  }
}
