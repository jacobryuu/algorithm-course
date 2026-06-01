package algo.complexity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class AmortizedAnalysisTest {

  @Test
  void templateMethodsThrowUnsupportedOperationException() {
    AmortizedAnalysis.DynamicArray<Integer> template = new AmortizedAnalysis.DynamicArray<>();

    assertThrows(UnsupportedOperationException.class, () -> template.append(1));
    assertThrows(UnsupportedOperationException.class, () -> template.add(1));
    assertThrows(UnsupportedOperationException.class, () -> template.get(0));
    assertThrows(UnsupportedOperationException.class, template::size);
    assertThrows(UnsupportedOperationException.class, template::capacity);
    assertThrows(UnsupportedOperationException.class, template::totalOperations);
  }

  @Test
  void solutionSupportsAppendAndGrowth() {
    AmortizedAnalysis.SolutionDynamicArray<Integer> array =
        new AmortizedAnalysis.SolutionDynamicArray<>();

    array.append(10);
    array.add(20);
    array.append(30);
    array.append(40);
    array.append(50);

    assertEquals(5, array.size());
    assertEquals(8, array.capacity());
    assertEquals(10, array.get(0));
    assertEquals(50, array.get(4));
    assertEquals(12L, array.totalOperations());
  }

  @Test
  void getRejectsInvalidIndex() {
    AmortizedAnalysis.SolutionDynamicArray<String> array =
        new AmortizedAnalysis.SolutionDynamicArray<>();
    array.add("only");

    assertThrows(IndexOutOfBoundsException.class, () -> array.get(-1));
    assertThrows(IndexOutOfBoundsException.class, () -> array.get(1));
  }
}
