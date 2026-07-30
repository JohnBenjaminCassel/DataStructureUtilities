package com.johnbenjamincassel.utilities.simpleMath;

import com.johnbenjamincassel.utilities.exceptions.UndefinedOperatorException;

public class ValueExpression {

	private double m_value;
	private char m_op;

	public ValueExpression(char op) {
		m_op = op;
	}

	public void setValue(double w) {
		m_value = w;
	}

	public boolean evaluate(double d) throws UndefinedOperatorException {
		return evaluate(m_op, d, m_value);
	}
	
	public static boolean evaluate(char op, double v1, double v2) throws UndefinedOperatorException {
		switch(op) {
		case '<':
			return v1 < v2;
		case '>' :
			return v1 > v2;
		case '=' :
			return v1 == v2;
		default: 
			throw new UndefinedOperatorException("Undefined operator:" + op);
		}
	}
	
}
