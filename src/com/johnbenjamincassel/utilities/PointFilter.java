package com.johnbenjamincassel.utilities;

public class PointFilter {
	public static boolean filterPoint(double value, double threshold, FilterType type) {
		if(type== FilterType.HIGHPASS){ return value >= threshold; }
		if(type== FilterType.LOWPASS){ return value <= threshold; }
		if(type== FilterType.BANDPASS){ return Math.abs(value) <= threshold; }
		if(type== FilterType.BANDSTOP){ return Math.abs(value) >= threshold; }
		throw new RuntimeException("Unrecognized filter type: "+ type);
	}
}
