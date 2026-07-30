package com.johnbenjamincassel.utilities.datastructures;

import java.util.Random;

public class StreamingSelector {
	
	private long m_currently_seen = 0;

	Object[] m_selected_objects;
	Random m_r = new Random(System.currentTimeMillis());
	
	public StreamingSelector(int selection_count) {
		 m_selected_objects = new Object[selection_count];
	}

	public void provideObject(Object o) {
		if(m_selected_objects.length > m_currently_seen) {
			m_selected_objects[(int) m_currently_seen] = o;
		}
		else {
			double threshold = m_selected_objects.length / (m_currently_seen + 1.0);
			double sample = m_r.nextDouble();
			if(sample < threshold) {
				sample = sample/threshold;
				m_selected_objects[(int)(sample * m_selected_objects.length)] = o;
			}
		}
		m_currently_seen++;
	}
	
	public Object[] getSelectedObjects() {
		int size = Math.min(m_selected_objects.length, (int) m_currently_seen);
		Object[] objs = new Object[size];
		for(int i = 0;i < size;i++) { objs[i] = m_selected_objects[i];}
		return objs;
	}
	
	public static void main(String[] args) {
		int count = 11;
		StreamingSelector ss = new StreamingSelector(10);
		for(int i = 1;i <= count;i++) {
			ss.provideObject(new Integer(i));
		}
		for(Object o : ss.getSelectedObjects()) {
			System.out.print(o + " ");
		}
		System.out.println();
	}
}
