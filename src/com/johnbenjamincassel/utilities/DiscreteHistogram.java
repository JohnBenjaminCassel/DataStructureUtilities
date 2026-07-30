package com.johnbenjamincassel.utilities;

import java.util.HashMap;

public class DiscreteHistogram {

	HashMap<Object, Integer> m_counts = new HashMap<Object, Integer>();
	
	public int addObjectToHistogram(Object obj) {
		int count = (m_counts.containsKey(obj))  
			? count = m_counts.get(obj) + 1
			: 1;
		m_counts.put(obj, count);
		return count;
	}
}
