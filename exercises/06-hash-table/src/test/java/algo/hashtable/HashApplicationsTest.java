package algo.hashtable;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Comparator;
import java.util.List;
import org.junit.jupiter.api.Test;

class HashApplicationsTest {

  @Test
  void longestConsecutiveSequenceHandlesDuplicatesAndEmptyInput() {
    assertEquals(4, HashApplications.longestConsecutiveSequence(new int[] {100, 4, 200, 1, 3, 2}));
    assertEquals(3, HashApplications.longestConsecutiveSequence(new int[] {1, 2, 0, 1}));
    assertEquals(0, HashApplications.longestConsecutiveSequence(new int[] {}));
  }

  @Test
  void groupAnagramsClustersEquivalentWords() {
    List<List<String>> grouped =
        HashApplications.groupAnagrams(new String[] {"eat", "tea", "tan", "ate", "nat", "bat"});

    assertEquals(
        List.of(List.of("bat"), List.of("nat", "tan"), List.of("ate", "eat", "tea")),
        normalize(grouped));
  }

  @Test
  void topKFrequentReturnsMostCommonValuesInDeterministicOrder() {
    assertIterableEquals(
        List.of(1, 2), HashApplications.topKFrequent(new int[] {1, 1, 1, 2, 2, 3}, 2));
    assertIterableEquals(List.of(4, 5, 6), HashApplications.topKFrequent(new int[] {4, 5, 6}, 10));
    assertIterableEquals(List.of(), HashApplications.topKFrequent(new int[] {1, 2}, 0));
  }

  @Test
  void wordPatternValidatesBijectiveMatches() {
    assertTrue(HashApplications.wordPattern("abba", "dog cat cat dog"));
    assertFalse(HashApplications.wordPattern("abba", "dog cat cat fish"));
    assertFalse(HashApplications.wordPattern("abba", "dog dog dog dog"));
    assertTrue(HashApplications.wordPattern("", "   "));
  }

  private static List<List<String>> normalize(List<List<String>> groups) {
    return groups.stream()
        .map(group -> group.stream().sorted().toList())
        .sorted(
            Comparator.comparingInt((List<String> list) -> list.size())
                .thenComparing(Object::toString))
        .toList();
  }
}
