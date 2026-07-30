package com.johnbenjamincassel.utilities.datastructures;

import java.util.HashSet;
import java.util.Random;

public class KRandomPick {

	public static HashSet<Integer> pickKRandom(Random r, int k, int bound) {

		HashSet<Integer> results = new HashSet<Integer>();
		if(bound < k) {
			for(int i = 0;i < bound;i++) {
				results.add(i);
			}
			return results;
		}
		do {
			results.add(r.nextInt(bound));
		} while(results.size() < k);
		return results;
	}
}
