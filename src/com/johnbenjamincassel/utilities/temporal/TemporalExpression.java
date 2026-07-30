package com.johnbenjamincassel.utilities.temporal;


import com.johnbenjamincassel.utilities.exceptions.UndefinedOperatorException;

public interface TemporalExpression {

	boolean satisfiedBy(TemporalInstant time) throws UndefinedOperatorException;

}
