package com.johnbenjamincassel.utilities.datastructures;

import java.util.ArrayList;

import org.joda.time.DateTime;

public class DateTimeWrapper {

	int index =0;
	int[] m_temporal_magnitudes = new int[]{1,1,1,0,0,0,0};
	
	public DateTimeWrapper(int mag) {
		setNextMagnitude(mag);
	}

	public DateTimeWrapper() {
	}

	public synchronized void setNextMagnitude(int mag) {
		m_temporal_magnitudes[index] = mag;
		index++;
	}

	public synchronized DateTime getDateTime() {
		return new DateTime(m_temporal_magnitudes[0],m_temporal_magnitudes[1],
				m_temporal_magnitudes[2],m_temporal_magnitudes[3],
				m_temporal_magnitudes[4],m_temporal_magnitudes[5],
				m_temporal_magnitudes[6]);

	}

}
