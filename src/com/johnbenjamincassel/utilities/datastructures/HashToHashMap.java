package com.johnbenjamincassel.utilities.datastructures;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;


public class HashToHashMap<K1,K2,V> {
	HashMap<K1, HashMap<K2,V>> key_to_key_members;
	
	public HashToHashMap() {
		key_to_key_members = new HashMap<K1, HashMap<K2,V>>(); 
	}
	
	public HashToHashMap(HashMap<K1, HashMap<K2,V>> given_list) {
		key_to_key_members = new HashMap<K1,HashMap<K2,V>>(given_list); 
	}
	
	public boolean equals(Object o) {
		HashToHashMap<K1,K2,V> other = (HashToHashMap<K1,K2,V>) o;
		if(! keySet().equals(other.keySet())) {
			return false;
		}
		for(K1 key: keySet()) {
			if(! get(key).equals(other.get(key))) {
				return false;
			}
		}
		return true;
	}

	public void clear() {
		key_to_key_members.clear();
		
	}

	public boolean containsKey(K1 k) {
		return key_to_key_members.containsKey(k);
	}
	
	public boolean keyContainsKey(K1 k, K2 k2) {
		return containsKey(k) && get(k).containsKey(k2);
	}

	public HashMap<K2,V> get(K1 key) {
		HashMap<K2,V> members = key_to_key_members.get(key);
		if(members == null) { return new HashMap<K2,V>(); }
		return members;
	}
	
	public V get(K1 k1, K2 k2) {
		return key_to_key_members.get(k1).get(k2);
	}

	public boolean isEmpty() {
		return key_to_key_members.isEmpty();
	}

	public Set<K1> keySet() {
		return  key_to_key_members.keySet();
	}

	public void put(K1 key, K2 k2, V value) {
		HashMap<K2, V> value_map = key_to_key_members.get(key);
		if(value_map == null) { value_map = new HashMap<K2, V>(); }
		value_map.put(k2, value);
		key_to_key_members.put(key, value_map);
	}
	
	public void putAll(K1 key, HashMap<K2, V> map) {
		HashMap<K2, V> value_map = key_to_key_members.get(key);
		if(value_map == null) { value_map = new HashMap<K2, V>(); }
		value_map.putAll(map);
		key_to_key_members.put(key, value_map);
	}

	public void remove(K1 key, V value) {
		HashMap<K2, V> value_list = key_to_key_members.get(key);
		if(value_list == null) { value_list = new HashMap<K2, V>(); }
		value_list.remove(value);
		key_to_key_members.put(key, value_list);
	}
	
	public int getValueCountForKey(K1 key) {
		return (containsKey(key)) ? get(key).size() : 0; 
	}

	public HashSet<V> getAllValues() {
		HashSet<V> all_values = new HashSet<V>();
		for(HashMap<K2, V> v_hash : key_to_key_members.values()) {
			all_values.addAll(v_hash.values());
		}
		return all_values;
	}

	public void retainKeys(Collection<K1> retained_keys) {
		Iterator<K1> key_iter = key_to_key_members.keySet().iterator();
		while(key_iter.hasNext()) {
			K1 key = key_iter.next();
			if(! retained_keys.contains(key)) { key_iter.remove(); }
		}
	}
}
