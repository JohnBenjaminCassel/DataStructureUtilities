package com.johnbenjamincassel.utilities;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map.Entry;
import java.util.Set;

public class ObjectCounter<T> {

	private HashMap<T, Integer> m_count;

	public ObjectCounter() {
		m_count = new HashMap<T,Integer>();
	}
	
	public void count(T t) {
		if(m_count.containsKey(t)) {
			m_count.put(t, m_count.get(t)+1);
		}
		else {
			m_count.put(t, 1);
		}
	}
	
	public void count(Set<T> st) {
		for(T t : st) { count(t); }
	}
	
	public HashMap<T, Integer> getCounts() { return m_count; }
	
	public ArrayList<T> getObjectsWithMaxCount() {
		ArrayList<T> max_objects = new ArrayList<T>();
		int max_count = 0;
		int e_val;
		for(Entry<T, Integer> entry : m_count.entrySet()) {
			e_val = entry.getValue();
			if(e_val > max_count) {
				max_count = e_val;
				max_objects.clear();
				max_objects.add(entry.getKey());
			}
			else if(e_val == max_count){
				max_objects.add(entry.getKey());	
			}
		}
		return max_objects;
		
	}
}
