package com.johnbenjamincassel.utilities.datastructures;

import java.util.ArrayList;

public class Pair<T1,T2> {
	public T1 m_o1;
	public T2 m_o2;

	public Pair(T1 o1, T2 o2) {
		m_o1=o1;
		m_o2=o2;
	}
	
	public static <T1,T2> HashToHashSet<T1,T2> convertToHashByFirst(
			ArrayList<Pair<T1,T2>> pair_list) {
		HashToHashSet<T1,T2> hash_by_first = new HashToHashSet<T1,T2>();
		for(Pair<T1,T2> p : pair_list) {
			hash_by_first.put(p.m_o1, p.m_o2);
		}
		return hash_by_first;
	}
}
