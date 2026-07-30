package com.johnbenjamincassel.utilities.generators;


import java.util.Random;


public class ShiftDrivenItemGenerator {
	
	private Random m_r;

	public ShiftDrivenItemGenerator(Random r) {
		m_r = r;
	}

	public int getNextItem(int input, float skip_likelihood) {
		int item = getNextItem(input);
		while(skip_likelihood > m_r.nextDouble()) { 
			item = getNextItem(item);
		}
		return item;
	}
	
	public int getNextItem(int input) {
		return (input << 1) + Math.round(m_r.nextFloat());
	}
	
	public static void main(String[] main) {
		ShiftDrivenItemGenerator ig = new ShiftDrivenItemGenerator(new Random(456));
		for(int i = 0;i < 10;i++) {
			int item = 1;
			for(int j = 0;j < 10;j++) {
				item = ig.getNextItem(item);
				System.out.print(item + "\t");
			}
			System.out.println();
		}
		
	}

}
