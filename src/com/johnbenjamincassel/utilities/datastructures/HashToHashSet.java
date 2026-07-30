package com.johnbenjamincassel.utilities.datastructures;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;



public class HashToHashSet<K,V> {

	HashMap<K, HashSet<V>> key_to_key_members;
	
	public HashToHashSet() {
		key_to_key_members = new HashMap<K, HashSet<V>>(); 
	}
	
	public HashToHashSet(HashMap<K, HashSet<V>> given_list) {
		key_to_key_members = new HashMap<K, HashSet<V>>(given_list); 
	}

	public void clear() {
		key_to_key_members.clear();
		
	}

	public boolean equals(Object o) {
		HashToHashSet<K,V> other = (HashToHashSet<K,V>) o;
		if(! keySet().equals(other.keySet())) {
			return false;
		}
		for(K key: keySet()) {
			if(! get(key).equals(other.get(key))) {
				return false;
			}
		}
		return true;
	}
	
	public boolean containsKey(K k) {
		return key_to_key_members.containsKey(k);
	}
	
	public boolean keyContainsValue(K k, V v) {
		return containsKey(k) && get(k).contains(v);
	}

	public HashSet<V> get(K key) {
		HashSet<V> members = key_to_key_members.get(key);
		if(members == null) { return new HashSet<V>(); }
		return members;
	}

	public boolean isEmpty() {
		return key_to_key_members.isEmpty();
	}

	public Set<K> keySet() {
		return  key_to_key_members.keySet();
	}

	public void put(K key, V value) {
		HashSet<V> value_list = key_to_key_members.get(key);
		if(value_list == null) { value_list = new HashSet<V>(); }
		value_list.add(value);
		key_to_key_members.put(key, value_list);
	}

	
	public void putAll(K key, Collection<V> values) {
		HashSet<V> value_list = key_to_key_members.get(key);
		if(value_list == null) { value_list = new HashSet<V>(); }
		value_list.addAll(values);
		key_to_key_members.put(key, value_list);
	}
	
	public void putAll(HashToHashSet<K,V> other_hash) {
		for(K key : other_hash.keySet()) {
			putAll(key, other_hash.get(key));
		}
	}

	public void remove(K key, V value) {
		HashSet<V> value_list = key_to_key_members.get(key);
		if(value_list == null) { value_list = new HashSet<V>(); }
		value_list.remove(value);
		key_to_key_members.put(key, value_list);
	}
	
	public void removeAll(HashSet<K> keys) { 
		for(K key : keys) {
			removeAll(key);
		}
	}
	
	public HashSet<V> removeAll(K key) {
		return key_to_key_members.remove(key);		
	}
	
	public void removeAll(HashToHashSet<K,V> hash) {
		for(K key : hash.keySet()) {
			HashSet<V> key_members = key_to_key_members.get(key);
			if(key_members != null) {
				key_members.removeAll(hash.get(key));
				key_to_key_members.put(key, key_members);
			}
		}
	}

	public int maxSize() {
		int max_size = 0;
		int size = 0;
		for(HashSet<V> set : values()) {
			size = set.size();
			if(size > max_size) { max_size = size; }
		}
		return max_size;
	}
	
	public Set<Map.Entry<K, HashSet<V>>> entrySet() {
		return key_to_key_members.entrySet();
	}

	public Collection<HashSet<V>> values() {
		return key_to_key_members.values();
	}
	
	public HashSet<V> getCombinedValues() {
		HashSet<V> combined_values = new HashSet<V>();
		for(HashSet<V> values : values()) {
			combined_values.addAll(values);
		}
		return combined_values;
	}
	
	
	
	
	public HashMap<K, Integer> getTransitivelyWithDistance(K key) {
		HashMap<K, Integer> distances = new HashMap<K, Integer>();
		distances.put(key, 0);
		if(! containsKey(key)) { return distances; }
		LinkedList<K> queue = new LinkedList<K>();
		for(V v : get(key)) {
			key = (K) v;
			distances.put(key, 1);
			queue.add(key);
		}
		while(! queue.isEmpty()) {
			key = queue.poll();
			if(! containsKey(key)) { continue; }
			int distance = distances.get(key);
			for(V v : get(key)) {
				key = (K) v;
				int previous_distance = Integer.MAX_VALUE;
				if(distances.containsKey(key)) {
					previous_distance = distances.get(key);
				}
				if(previous_distance > distance + 1) {
					distances.put(key, distance + 1);
					queue.add(key);
				}
			}
		}
		return distances;
	}
	
	public HashToHashSet<V, K> buildInverseHash() {
		HashToHashSet<V, K> inverse_hash = new HashToHashSet<V, K>();
		for(Map.Entry<K, HashSet<V>> entry : entrySet()) {
			for(V value : entry.getValue()) {
				inverse_hash.put(value, entry.getKey());
			}
		}
		return inverse_hash;
	}
	
	public int getValueCountForKey(K key) {
		return (containsKey(key)) ? get(key).size() : 0; 
	}
	
	public void printContent() {
		for(Map.Entry<K, HashSet<V>> entry : entrySet()) {
			System.out.print(entry.getKey() + ": ");
			for(V value : entry.getValue()) {
				System.out.print(value + " ");
			}
			System.out.println();
		}
	}

	public HashMap<K, V> pickOneFromEachSet() {
		HashMap<K, V> one_from_each = new HashMap<K, V>();
		for(Map.Entry<K, HashSet<V>> entry : entrySet()) { 
			for(V v : entry.getValue()) {
				one_from_each.put(entry.getKey(), v);
				break;
			}
		}
		return one_from_each;
	}

	public void clearEmptyKeys() {
		HashSet<K> keys_to_remove = new HashSet<K>();
		for(Map.Entry<K, HashSet<V>> entry : entrySet()) {
			if(entry.getValue().isEmpty()) {
				keys_to_remove.add(entry.getKey());
			}
		}
		removeAll(keys_to_remove);
	}	
}
