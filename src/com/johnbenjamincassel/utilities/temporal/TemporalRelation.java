package com.johnbenjamincassel.utilities.temporal;

public enum TemporalRelation {
	AFTER;

	public static TemporalRelation parse(String tr) {
		if(tr.equalsIgnoreCase("after")) { return AFTER; }
		throw new RuntimeException("Unrecognized temporal relation: "+tr);
	}
}
