package algo.stackqueue;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

class StackDesignTest {
  private final StackDesign.Solution solution = new StackDesign.Solution();

  @Test
  void minStackTracksMinimumAcrossPushesAndPops() {
    StackDesign.MinStackSolution stack = new StackDesign.MinStackSolution();
    stack.push(-2);
    stack.push(0);
    stack.push(-3);

    assertEquals(-3, stack.getMin());
    assertEquals(-3, stack.pop());
    assertEquals(0, stack.top());
    assertEquals(-2, stack.getMin());
  }

  @Test
  void minStackThrowsWhenEmpty() {
    StackDesign.MinStackSolution stack = new StackDesign.MinStackSolution();

    assertThrows(NoSuchElementException.class, stack::pop);
    assertThrows(NoSuchElementException.class, stack::top);
    assertThrows(NoSuchElementException.class, stack::getMin);
  }

  @Test
  void maxStackSupportsTopMaxAndPopMax() {
    StackDesign.MaxStackSolution stack = new StackDesign.MaxStackSolution();
    stack.push(5);
    stack.push(1);
    stack.push(5);

    assertEquals(5, stack.top());
    assertEquals(5, stack.popMax());
    assertEquals(1, stack.top());
    assertEquals(5, stack.peekMax());
    assertEquals(1, stack.pop());
    assertEquals(5, stack.top());
  }

  @Test
  void maxStackThrowsWhenEmpty() {
    StackDesign.MaxStackSolution stack = new StackDesign.MaxStackSolution();

    assertThrows(NoSuchElementException.class, stack::pop);
    assertThrows(NoSuchElementException.class, stack::top);
    assertThrows(NoSuchElementException.class, stack::peekMax);
    assertThrows(NoSuchElementException.class, stack::popMax);
  }

  @Test
  void isValidRecognizesBalancedAndUnbalancedInputs() {
    assertTrue(solution.isValid("()[]{}"));
    assertTrue(solution.isValid("{[()()]}"));
    assertTrue(solution.isValid(""));
    assertFalse(solution.isValid("(]"));
    assertFalse(solution.isValid("([)]"));
    assertFalse(solution.isValid("]"));
  }

  @Test
  void decodeStringHandlesNestedAndMultiDigitCounts() {
    assertEquals("aaabcbc", solution.decodeString("3[a]2[bc]"));
    assertEquals("accaccacc", solution.decodeString("3[a2[c]]"));
    assertEquals("abccdcdcdxyz", solution.decodeString("abc3[cd]xyz"));
    assertEquals("aaaaaaaaaa", solution.decodeString("10[a]"));
    assertEquals("", solution.decodeString(null));
  }

  @Test
  void templateClassesAndMethodsRemainUnimplemented() {
    StackDesign template = new StackDesign();
    StackDesign.MinStack minStack = new StackDesign.MinStack();
    StackDesign.MaxStack maxStack = new StackDesign.MaxStack();

    assertThrows(UnsupportedOperationException.class, () -> template.isValid("()"));
    assertThrows(UnsupportedOperationException.class, () -> template.decodeString("1[a]"));
    assertThrows(UnsupportedOperationException.class, () -> minStack.push(1));
    assertThrows(UnsupportedOperationException.class, minStack::pop);
    assertThrows(UnsupportedOperationException.class, minStack::top);
    assertThrows(UnsupportedOperationException.class, minStack::getMin);
    assertThrows(UnsupportedOperationException.class, () -> maxStack.push(1));
    assertThrows(UnsupportedOperationException.class, maxStack::pop);
    assertThrows(UnsupportedOperationException.class, maxStack::top);
    assertThrows(UnsupportedOperationException.class, maxStack::peekMax);
    assertThrows(UnsupportedOperationException.class, maxStack::popMax);
  }
}
