package com.johnbenjamincassel.utilities;

import java.util.HashMap;


public class PointProfiler {

	HashMap<String, HashMap<String, NormalSummary>> m_point_map; 
	String m_previous_point;
	long m_previous_time;
	
	public PointProfiler() { 
		m_previous_point = null; 
		m_point_map = new HashMap<String, HashMap<String, NormalSummary>>();
	}
	
	public void givePoint(String point) {
		if(m_previous_point != null) {
			long length = System.currentTimeMillis() - m_previous_time;
			HashMap<String, NormalSummary> end_map 
				= (m_point_map.containsKey(m_previous_point)) 
				? m_point_map.get(m_previous_point) 
				: new HashMap<String, NormalSummary>();
			NormalSummary ns 
				= (end_map.containsKey(point)) 
				? end_map.get(point) 
				: new NormalSummary(length);
			ns.newValue(length);
			end_map.put(point, ns);
			m_point_map.put(m_previous_point, end_map);
		}
		m_previous_point = point;
		m_previous_time = System.currentTimeMillis();
	}

	public void giveEndPoint(String point) {
		givePoint(point);
		m_previous_point = null;
	}

	public StringBuffer getRepresentation(StringBuffer sb) {
		for(String start : m_point_map.keySet()) {
			sb.append(start);
			sb.append("\n");
			HashMap<String, NormalSummary> endpoints = m_point_map.get(start);
			for(String end : endpoints.keySet()) {
				sb.append("\t");
				sb.append(end);
				sb.append(" : ");
				NormalSummary ns = endpoints.get(end);
				ns.getRepresentation(sb);
				sb.append("\n");
			}
		}
		return sb;
	}

	
}
