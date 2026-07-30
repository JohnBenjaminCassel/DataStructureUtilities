package com.johnbenjamincassel.utilities;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;



public class CollectionsUtilities<K,T> {
	
	public HashMap<T, Integer> buildHashCodeMap(Collection<T> c) {
		HashMap<T, Integer> code_map = new HashMap<T, Integer>();
		for(T t : c) {
			code_map.put(t, t.hashCode());
		}
		return code_map;
	}
	
	public static boolean containsOnly(Collection c, Collection only_set) {
		HashSet hash = new HashSet(c);
		hash.removeAll(only_set);
		return hash.isEmpty();
	}
	
	public HashSet<T> mapSetToSet(Collection<K> source_set, 
			Map<K,T> map, boolean include_null){
		HashSet<T> result_set = new HashSet<T>();
		for(K k : source_set) {
			if(map.containsKey(k)) {
				T t = map.get(k);
				if(include_null || t!=null) {
					result_set.add(t);
				}
			}
		}
		return result_set;
	}
	
	public int compareLists(List<Comparable<T>> c1, 
			List<T> c2) {
		int min_count = Math.min(c1.size(), c2.size());
		for(int i = 0;i < min_count;i++) {
			int comp = c1.get(i).compareTo(c2.get(i));
			if(comp != 0) {
				return comp;
			}
		}
		return new Integer(c1.size()).compareTo(c2.size());
	}
}
