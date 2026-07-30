package com.johnbenjamincassel.utilities;

import java.util.Random;

public class AliasMethod<T extends Comparable>{
	Comparable[][] m_values;
	double[] m_splits;
	
	public AliasMethod(Comparable[] items, double[] probabilities) {
		double partition = 1.0/items.length;
		m_values = new Comparable[items.length][2];
		m_splits = new double[probabilities.length];
		for(int i = 0;i < items.length;i++) {
			int min_index = FindExtremum.findMinimumIndexOverBound(probabilities, 0);
			if(min_index < 0) { throw new RuntimeException("Alias constructor is broken"); }
			double density = Math.min(probabilities[min_index], partition);
			probabilities[min_index] -= density;
			m_values[i][0] = items[min_index];
			m_splits[i] = density;
			// need to fill in bucket
			if(density < partition) {
				int max_index = FindExtremum.findMaximumIndex(probabilities);
				density = Math.min(probabilities[max_index], partition);
				probabilities[max_index] -= density;
				m_values[i][1] = items[max_index];
			}
			else {
				m_values[i][1] = items[min_index];
			}
		}
	}
	
	public Comparable sample(Random r) {
		double sample = r.nextDouble();
		double partition = 1.0/m_values.length;
		int bin = (int)(sample/partition);
		double split = sample-(partition*bin);
		if(split > m_splits[bin]) { return m_values[bin][1]; }
		return m_values[bin][0];
	}
	
	
}
