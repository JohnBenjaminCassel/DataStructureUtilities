package com.johnbenjamincassel.utilities;

import java.util.Random;

public class GeometricDistributionGenerator {

	private double m_p;

	public GeometricDistributionGenerator(double p) {
		m_p = p;
	}
	
	public int sample(Random r) {
		int i = 0;
		while(r.nextDouble() < m_p) {
			i++;
		}
		return i;
	}
}
