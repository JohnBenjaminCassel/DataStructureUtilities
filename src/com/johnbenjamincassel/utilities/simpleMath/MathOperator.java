package com.johnbenjamincassel.utilities.simpleMath;

import com.johnbenjamincassel.utilities.exceptions.UndefinedOperatorException;

public enum MathOperator {
	PLUS('+'),
	MINUS('-'),
	MULTIPLY('*');
	
	private final char m_arg;
	
	MathOperator(char arg) {
		m_arg=arg;
	}
	
	public static MathOperator getOperator(char op) throws UndefinedOperatorException {
		switch(op) {
		case '+': return PLUS;
		case '-': return MINUS;
		case '*' : return MULTIPLY;
		default: throw new UndefinedOperatorException("Undefined operator: "+op);
		}
	}
}
