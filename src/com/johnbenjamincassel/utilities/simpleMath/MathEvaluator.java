package com.johnbenjamincassel.utilities.simpleMath;

import com.johnbenjamincassel.utilities.exceptions.UndefinedOperatorException;



public class MathEvaluator {
	
	public static double evaluate(char op, double arg1, double arg2) throws UndefinedOperatorException {
		return evaluate(MathOperator.getOperator(op), arg1, arg2);
	}
	
	public static double evaluate(MathOperator mo, double arg1, double arg2) throws UndefinedOperatorException {
		switch(mo) {
		case PLUS:
			return arg1+arg2;
		case MULTIPLY:
			return arg1*arg2;
		case MINUS:
			return arg1-arg2;
		default:
			throw new UndefinedOperatorException("Unknown operator: "+mo);
		}
	}
}
