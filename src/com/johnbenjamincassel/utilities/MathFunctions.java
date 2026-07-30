package com.johnbenjamincassel.utilities;

public class MathFunctions {



    /**
     * Returns the value ln[ gamma(xx)] for xx > 0 Implementation based on W.H.
     * Press et al. <i>Numerical Recipes in C</i> , 2nd Ed., Cambridge
     * University Press, 1992.
     *
     * @param xx
     * @return the value of ln[ gamma(xx)] for xx > 0.
     */
    public static double gammaln(double val) {
        if (val <= 0) {
            throw new RuntimeException("Argument has to be greater then zero.");
        }

        final double[] cof = {76.18009172947146,
                              -86.50532032941677,
                              24.01409824083091,
                              -1.231739572450155,
                              0.1208650973866179e-2,
                              -0.5395239384953e-5};

        double x = val;
        double y = val;
        double tmp = x + 5.5;
        tmp -= (x + 0.5) * Math.log(tmp);

        double ser = 1.000000000190015;
        for (int j = 0; j < 6; ++j) {
            ser += cof[j] / ++y;
        }

        return -tmp + Math.log(2.5066282746310005 * ser / x);
    }

	
}
