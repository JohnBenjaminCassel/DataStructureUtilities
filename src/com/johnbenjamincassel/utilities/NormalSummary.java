package com.johnbenjamincassel.utilities;

/**
 * <p>Title: </p>
 *
 * <p>Description: </p>
 *
 * <p>Copyright: Copyright (c) 2006</p>
 *
 * <p>Company: </p>
 *
 * @author not attributable
 * @version 1.0
 */
public class NormalSummary {
    double m_count;
    double m_sum;
    double m_sum_squares;
    public NormalSummary(double starting_value) {
        m_count = 1;
        m_sum = starting_value;
        m_sum_squares = starting_value * starting_value;
    }

    public void newValue(double value) {
        m_count++;
        m_sum += value;
        m_sum_squares += (value * value);
    }

    public void newValue(double value, double weight) {
        m_count += weight;
        m_sum += value;
        m_sum_squares += (value * value);
    }

    public double getAverage() { return m_sum/m_count; }

    public double getStandardDev() { return  Math.sqrt(getVariance()); }

    private double getVariance() {
        if(m_count > 1) {
            double variance =  ((m_count * m_sum_squares)-(m_sum * m_sum))
                               /(m_count * (m_count - 1));
            return (variance > 0) ? variance : 1;
        }
        return 1;
    }

	public StringBuffer getRepresentation(StringBuffer sb) {
		sb.append(getAverage());
		sb.append(", ");
		sb.append(getStandardDev());
		return sb;
	}
}
