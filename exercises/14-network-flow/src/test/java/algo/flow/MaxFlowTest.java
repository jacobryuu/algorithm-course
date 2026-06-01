package algo.flow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MaxFlowTest {

  private final MaxFlow maxFlow = new MaxFlow();

  @Test
  void classicCapacityNetworkProducesSameMaxFlowAcrossAlgorithms() {
    int[][] capacity = {
      {0, 16, 13, 0, 0, 0},
      {0, 0, 10, 12, 0, 0},
      {0, 4, 0, 0, 14, 0},
      {0, 0, 9, 0, 0, 20},
      {0, 0, 0, 7, 0, 4},
      {0, 0, 0, 0, 0, 0}
    };
    assertEquals(23, maxFlow.fordFulkerson(6, capacity, 0, 5));
    assertEquals(23, maxFlow.edmondsKarp(6, capacity, 0, 5));
    assertEquals(23, maxFlow.dinic(6, capacity, 0, 5));
  }
}
