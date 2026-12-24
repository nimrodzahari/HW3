package il.ac.tau.cs.software1.collections;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Comparator;
import java.util.Collections;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Integer> result = new HashMap<>();
		Map<Character, Map<String, Integer>> auxil = new HashMap<>();

		for (int i = 0; i < mapsList.size(); i++){
			Map<Character, Set<String>> map = mapsList.get(i);
			for (Character key : map.keySet()){
				if (!result.containsKey(key)){
					result.put(key, 0);
					auxil.put(key, new HashMap<>());
				}
				for (String s : map.get(key)){
					Map<String, Integer> counts = auxil.get(key);
					if (counts.containsKey(s)){
						counts.put(s, counts.get(s) + 1);
					} else {
						counts.put(s, 1);
					}
				}
			}
		}

		for (Character key : auxil.keySet()){
			int max = 0;
			for (int count : auxil.get(key).values()){
				if (count > max){
					max = count;
				}
			}
			result.put(key, max);
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> result = new ArrayList<>(lst);
		Comparator<Integer> comparator = (a, b) -> Double.compare(Math.cos(a % p), Math.cos(b % p));
		Collections.sort(result, comparator);
		return result;
	}
}
