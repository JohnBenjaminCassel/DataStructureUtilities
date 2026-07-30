package com.johnbenjamincassel.utilities;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;


public class CollectionPrinter {
	public static void printCollection(Collection c) {
		System.out.println(getCollectionString(c).toString());
	}
	
	public static StringBuffer getMapString(HashMap m) {
		return getMapString(m, "\t");
	}
	
	public static StringBuffer getMapString(HashMap m, String entry_separator) {
		StringBuffer sb = new StringBuffer();
		for(Object o : m.entrySet()) {
			Map.Entry e = (Entry) o;
			sb.append(e.getKey());
			sb.append(":");
			sb.append(e.getValue());
			sb.append(entry_separator);
		}
		return sb;
		
	}
	
	public static void printMap(HashMap m) {
		System.out.print(getMapString(m));
	}
	
	public static void printMap(HashMap m, String entry_separator) {
		System.out.print(getMapString(m,entry_separator));
	}

	public static StringBuffer getCollectionString(Collection c) {
		StringBuffer sb = new StringBuffer();
		for(Object o : c) {
			sb.append(o);
			sb.append("\t");
		}
		return sb;
	}
}
