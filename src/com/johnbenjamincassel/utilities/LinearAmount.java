package com.johnbenjamincassel.utilities;

public class LinearAmount {
	double m_x_intercept;
	double m_y_intercept;
	public LinearAmount(double x_intercept, double y_intercept) {
		m_x_intercept = x_intercept;
		m_y_intercept = y_intercept;
	}
	
	public double getY(double x) {
		return m_y_intercept * (1- (x/m_x_intercept));
	}	
}


