package com.johnbenjamincassel.utilities.datastructures;

import java.util.ArrayList;
import java.util.Random;

public class ThreeSat {
	int term_count = 12;

	int var_count = 3;

	Term[] terms;

	public static void main(String[] args) {
		new ThreeSat();
	}

	public ThreeSat() {
		while (term_count > 5) {
			Random r = new Random();
			terms = new Term[term_count];
			for (int i = 0; i < term_count; i++) {
				terms[i] = new Term(r);
			}

			boolean[] vars = new boolean[var_count];
			if (!tryAssignments(vars, 0)) {
				System.out.println(term_count + " " + getConflictCount());
				term_count--;
			}
			else {
				
			}
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	
	public int getConflictCount() { return getConflicts().size(); }

	public ArrayList<int[]> getConflicts() {
		ArrayList<int[]> conflicts = new ArrayList<int[]>();
		for (int i = 0; i < term_count; i++) {
			for (int j = i+1; j < term_count; j++) { 
				for(Integer var : terms[i].getConflicts(terms[j])) {
					conflicts.add(new int[]{i,j,var});
				}
			}
		}
		return conflicts;
	}
	
	public void printConflictGraph() {
		
		for(int[] c : getConflicts()) {
			System.out.println(c[0] + " -- " + c[1] + " [label=\"" + c[2] + "\"];");
		}
	}
	
	public boolean tryAssignments(boolean[] vars, int index) {
		if (index == vars.length) {
			for (Term term : terms) {
				if (!term.satisfied(vars)) {
					return false;
				}
			}
			return true;
		}

		vars[index] = true;
		if (tryAssignments(vars, index + 1)) {
			return true;
		}
		vars[index] = false;
		return tryAssignments(vars, index + 1);
	}

	class Term {
		Integer[] var;

		boolean[] true_term = new boolean[3];

		public Term(Random r) {
			var = KRandomPick.pickKRandom(r, 3, var_count).toArray(
					new Integer[3]);
			true_term = new boolean[] { r.nextBoolean(), r.nextBoolean(),
					r.nextBoolean() };
		}

		public boolean satisfied(boolean[] vars) {
			for (int i = 0; i < 3; i++) {
				if (true_term[i] == vars[var[i]]) {
					return true;
				}
			}
			return false;
		}

		public String toString() {
			String rep = "(";
			for (int i = 0; i < var.length; i++) {
				if (!true_term[i]) {
					rep += "!";
				}
				rep += var[i];
				rep += " ";
			}
			return rep + ")";
		}
		
		public ArrayList<Integer> getConflicts(Term t) {
			ArrayList<Integer> conflicts 
				= new ArrayList<Integer>(5);
			for(int i = 0;i < var.length;i++) {
				for(int j = 0;j < var.length;j++) { 
					if(var[i] == t.var[j] && (true_term[i]==t.true_term[j])) {
						conflicts.add(var[i]);
					}
				}
			}
			
			return conflicts;
		}
	}
}
