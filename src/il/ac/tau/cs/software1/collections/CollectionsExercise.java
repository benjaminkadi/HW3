package il.ac.tau.cs.software1.collections;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * 
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> counts = new HashMap<>();
		Map<Character, Integer> result = new HashMap<>();

		for (Map<Character, Set<String>> dict : mapsList) {
			for (Map.Entry<Character, Set<String>> entry : dict.entrySet()) {
				char key = entry.getKey();

				result.putIfAbsent(key, 0);
				counts.putIfAbsent(key, new HashMap<>());

				Map<String, Integer> words = counts.get(key);

				for (String word : entry.getValue()) {
					int count = words.getOrDefault(word, 0) + 1;
					words.put(word, count);

					result.put(key, Math.max(result.get(key), count));
				}
			}
		}

		return result;
	}

	/*
	 * @pre: p is a prime number
	 * 
	 * @pre: the numbers in lst are not negative
	 * 
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> sorted = new ArrayList<>(lst);

		Comparator<Integer> byCosine = (a, b) -> Double.compare(Math.cos(a % p), Math.cos(b % p));

		Collections.sort(sorted, byCosine);

		return sorted;
	}
}
