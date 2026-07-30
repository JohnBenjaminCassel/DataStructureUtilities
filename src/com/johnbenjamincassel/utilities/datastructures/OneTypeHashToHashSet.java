package com.johnbenjamincassel.utilities.datastructures;

import java.util.HashSet;
import java.util.LinkedList;



public class OneTypeHashToHashSet<K> extends HashToHashSet<K, K> {
	
	public HashSet<K> getTransitivelyInclusive(K key) { 
		HashSet<K> set= new HashSet<K>();
		
		LinkedList<K> queue = new LinkedList<K>();
		queue.add(key);
		while(! queue.isEmpty()) {
			K k = queue.poll();
			if(set.contains(k)) { continue; }
			set.add(k);
			queue.addAll(get(k));
		}
		
		return set;
	}
	
	
	public HashSet<K> getTransitively(K key) { 
		HashSet<K> set= new HashSet<K>();
		
		LinkedList<K> queue = new LinkedList<K>(get(key));
		while(! queue.isEmpty()) {
			K k = queue.poll();
			if(set.contains(k)) { continue; }
			set.add(k);
			queue.addAll(get(k));
		}
		
		return set;
	}
	
	public HashSet<K> getLeaves(K k) {
		HashSet<K> leaf_set= new HashSet<K>();
		for(K v : getTransitively(k)) {
			if(get((K) v).isEmpty()) { leaf_set.add(v); }
		}
		return leaf_set;
	}
}
