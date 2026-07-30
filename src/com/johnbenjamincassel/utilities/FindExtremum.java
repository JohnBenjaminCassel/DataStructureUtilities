package com.johnbenjamincassel.utilities;

public class FindExtremum {

	public static int findMinimumIndex(double[] array) {
		int min_index = array.length-1;
		double min_value = array[array.length-1];
		for(int i=min_index-1;i >=0;i--) {
			if(array[i] < min_value) { min_index = i; }
		}
		return min_index;
	}
	
	public static int findMaximumIndex(double[] array) {
		int max_index = array.length-1;
		double max_value = array[array.length-1];
		for(int i=max_index-1;i >=0;i--) {
			if(array[i] > max_value) { max_index = i; }
		}
		return max_index;
	}
	
	
	public static int findMinimumIndexOverBound(double[] array, double bound) {
		int min_index = -1;
		double min_value = bound;
		for(int i=array.length-1;i >=0;i--) {
			if(array[i] > bound && array[i] < min_value) { min_index = i; }
		}
		return min_index;
	}
}
