package com.johnbenjamincassel.utilities.datastructures;

public class WeightedThing<T> implements Comparable<WeightedThing<T>> {
	T m_thing;
	double m_weight;
	private boolean m_maximize;
	
	
	public WeightedThing(T thing, double weight) { 
		this(thing, weight, true);
	}
	
	public WeightedThing(T thing, double weight, boolean maximize) {
		m_thing = thing;
		m_weight = weight;
		m_maximize = maximize;
	}
	
	public int compareTo(WeightedThing<T> o) {
		int result = Double.compare(m_weight, o.getWeight());
		return (m_maximize) ? -result : result;
	}
	
	public double getWeight() {
		return m_weight;
	}
	
	public T getThing() { return m_thing; }

	public void setWeight(double w) {
		m_weight = w;
	}

}
