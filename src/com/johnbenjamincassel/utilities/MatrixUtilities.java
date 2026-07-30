package com.johnbenjamincassel.utilities;

import Jama.Matrix;

public class MatrixUtilities {

	public static Matrix repmat(Matrix mat, int m, int n) {
		Matrix repmat = new Matrix(m * mat.getRowDimension(), 
				n * mat.getColumnDimension());
		for(int i = 0;i < m;i++) {
			for(int j =0;j < n;j++) {
				repmat.setMatrix(i * mat.getRowDimension(), 
						((i+1) * mat.getRowDimension())-1, 
						j * mat.getColumnDimension(), 
						((j+1) * mat.getColumnDimension())-1, 
						mat);
			}
		}
		return repmat;
	}
	
	public static void main(String[] args) {
		double[][] d = new double[][]{{1.0,0.0},{0.0,1.0}};
		Matrix mat = new Matrix(d);
		Matrix rmat = repmat(mat,3,4);
		rmat.print(3, 1);
	}
}
