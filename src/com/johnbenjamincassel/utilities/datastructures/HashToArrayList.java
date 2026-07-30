package com.johnbenjamincassel.utilities.datastructures;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;


public class HashToArrayList<K,V>  {
	HashMap<K, ArrayList<V>> key_to_key_members;
	
	public HashToArrayList() {
		key_to_key_members = new HashMap<K, ArrayList<V>>(); 
	}
	
	public HashToArrayList(HashMap<K, ArrayList<V>> given_list) {
		key_to_key_members = new HashMap<K, ArrayList<V>>(given_list); 
	}

	public void clear() {
		key_to_key_members.clear();
	}

	public boolean containsKey(K k) {
		return key_to_key_members.containsKey(k);
	}
	
	public boolean keyContainsValue(K k, V v) {
		return containsKey(k) && get(k).contains(v);
	}

	public ArrayList<V> get(K key) {
		ArrayList<V> members = key_to_key_members.get(key);
		if(members == null) { return new ArrayList<V>(); }
		return members;
	}

	public boolean isEmpty() {
		return key_to_key_members.isEmpty();
	}

	public Set<K> keySet() {
		return  key_to_key_members.keySet();
	}
	
	public void putAll(HashMap<K,V> hash) {
		for(K key : hash.keySet()) {
			put(key, hash.get(key));
		}
	}

	public void put(K key, V value) {
		ArrayList<V> value_list = key_to_key_members.get(key);
		if(value_list == null) { value_list = new ArrayList<V>(); }
		value_list.add(value);
		key_to_key_members.put(key, value_list);
	}

	
	public void putAll(K key, Collection<V> values) {
		ArrayList<V> value_list = key_to_key_members.get(key);
		if(value_list == null) { value_list = new ArrayList<V>(); }
		value_list.addAll(values);
		key_to_key_members.put(key, value_list);
	}

	public void remove(K key, V value) {
		ArrayList<V> value_list = key_to_key_members.get(key);
		if(value_list == null) { value_list = new ArrayList<V>(); }
		value_list.remove(value);
		key_to_key_members.put(key, value_list);
	}
	
	public Set<Map.Entry<K, ArrayList<V>>> entrySet() {
		return key_to_key_members.entrySet();
	}

	public Collection<ArrayList<V>> values() {
		return key_to_key_members.values();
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
	
	public HashToArrayList<V, K> buildInverseHash() {
		HashToArrayList<V, K> inverse_hash = new HashToArrayList<V, K>();
		for(Map.Entry<K, ArrayList<V>> entry : entrySet()) {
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
		for(Map.Entry<K, ArrayList<V>> entry : entrySet()) {
			System.out.print(entry.getKey() + ": ");
			for(V value : entry.getValue()) {
				System.out.print(value + " ");
			}
			System.out.println();
		}
	}
}
