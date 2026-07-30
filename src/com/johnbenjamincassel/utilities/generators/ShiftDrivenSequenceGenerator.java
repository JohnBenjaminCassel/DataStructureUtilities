package com.johnbenjamincassel.utilities.generators;

import java.util.ArrayList;
import java.util.Random;

public class ShiftDrivenSequenceGenerator {	
	private Random m_r;
	private double m_skip_likelihood = 0.05;
	private double m_another_likelihood = 0.9;

	
	
	public ShiftDrivenSequenceGenerator(Random r) {
		m_r = r;
	}





	public ArrayList<ArrayList<Integer>> generateItemsetSequence(int setCount) {
		int set_seed = 1;
		ArrayList<ArrayList<Integer>> sequence 
			= new ArrayList<ArrayList<Integer>>();
		ShiftDrivenItemsetGenerator setgen 
			= new ShiftDrivenItemsetGenerator(m_r);
		for(int i = 0;i < setCount;i++) {
			ArrayList<Integer> new_itemset = new ArrayList<Integer>(setgen.generateItemset(set_seed, 
					m_another_likelihood, m_skip_likelihood));
			
			set_seed = new_itemset.get(m_r.nextInt(new_itemset.size()));
			sequence.add(new_itemset);
		}
		
		return sequence;
		
	}
	
	
	
	
	
	public static void main(String[] args) {
		Random r = new Random(456);
		ShiftDrivenSequenceGenerator sdsg 
			= new ShiftDrivenSequenceGenerator(r);
		for(int i = 0;i < 5;i++) {
			ArrayList<ArrayList<Integer>> seq = sdsg.generateItemsetSequence(5);
			for(ArrayList<Integer> set : seq) {
				for(Integer item : set) {
					System.out.print(item + ";");
				}
				System.out.print("\t");
			}
			System.out.println();
		}
	}
}
