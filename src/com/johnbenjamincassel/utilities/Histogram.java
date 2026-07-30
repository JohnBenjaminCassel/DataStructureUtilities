package com.johnbenjamincassel.utilities;

public class Histogram {

	private double m_lower_point;
	private double m_upper_point;
	private int m_total_count;
	private int[] m_bins;
	private int[] m_outlier_bins;

	public Histogram(double lower_point, double upper_point, int bin_count) {
		m_lower_point = lower_point;
		m_upper_point = upper_point;
		m_total_count = 0;
		m_bins = new int[bin_count];
		m_outlier_bins = new int[2];
	}
	
	public int addValueToHistogram(double value) {
		int bin;
		if(value < m_lower_point) {
			bin = -1;
			setOutlierBin(0);
		}
		else if(value >= m_upper_point) {
			bin = m_bins.length;
			setOutlierBin(1);
		}
		else {
			bin = (int) (m_bins.length * (m_upper_point-value)/(m_upper_point-m_lower_point));
			setBin(bin);
		}
		return bin;
	}
	
	private synchronized void setOutlierBin(int bin) {
		m_outlier_bins[bin]++;
		m_total_count++;
	}
	
	private synchronized void setBin(int bin) {
		m_bins[bin]++;
		m_total_count++; 
	}
	
	public synchronized void printHistogramByPercentage() {
		System.out.println("Below "+m_lower_point+":  "+(m_outlier_bins[0]/m_total_count));
		double bin_length = (m_upper_point-m_lower_point)/m_bins.length;
		for(int i = 0;i < m_bins.length;i++) { 
			System.out.print("From ");
			System.out.print(i*bin_length);
			System.out.print(" to ");
			System.out.print((i+1)*bin_length);
			System.out.print(": ");
			System.out.println(m_bins[i]);
		}
		System.out.println("Above "+m_upper_point+":  "+(m_outlier_bins[1]/m_total_count));
	}
}
