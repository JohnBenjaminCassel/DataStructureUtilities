package com.johnbenjamincassel.utilities.generators;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;

public class ShiftDrivenItemsetGenerator {
	Random m_r;
	ShiftDrivenItemGenerator m_item_gen;
	
	public ShiftDrivenItemsetGenerator(Random r) {
		m_r = r;
		m_item_gen = new ShiftDrivenItemGenerator(m_r);
	}
	
	
	public int getNextItem(HashSet<Integer> itemset, 
			double skip_likelihood, boolean allow_repeats) {
		int item = m_item_gen.getNextItem(getRandomItem(itemset));	
		while(skip_likelihood > m_r.nextDouble() 
			|| (itemset.contains(item) && ! allow_repeats)) { 
			item = m_item_gen.getNextItem(item);
		}
		return item;
	}
	
	public HashSet<Integer> generateItemset(int item, 
			double another_item_likelihood, 
			double skip_likelihood) {
		HashSet<Integer> itemset = new HashSet<Integer>();
		item = m_item_gen.getNextItem(item);
		itemset.add(item);
		while(another_item_likelihood > m_r.nextDouble()) {
			item = m_item_gen.getNextItem(getRandomItem(itemset));	
			while(skip_likelihood > m_r.nextDouble() || itemset.contains(item)) { 
				item = m_item_gen.getNextItem(item);
			}
			itemset.add(item);
		}
		return itemset;
	}
	
	public <T> T getRandomItem(Collection<T> coll) {
		T[] array = (T[]) coll.toArray();
		int index = (int) Math.floor(m_r.nextDouble() * array.length);
		return array[index];
	}
	
	public static void main(String[] args) {
		ShiftDrivenItemsetGenerator itemset_gen = new ShiftDrivenItemsetGenerator(new Random(456));
		HashMap<Integer,Integer> item_to_count = new HashMap<Integer,Integer>();
		for(int setcount=0;setcount < 100;setcount++) {
			for(Integer item : itemset_gen.generateItemset(1,0.75F, 0.1F)) {
				if(item_to_count.containsKey(item)) {
					item_to_count.put(item, item_to_count.get(item) + 1);
				}
				else {
					item_to_count.put(item, 1);
				}
			}
		}
		for(Integer item : item_to_count.keySet()) {
			int count = item_to_count.get(item);
			if(count == 1){ continue; }
			System.out.print(item + ":" + count + "\t");
		}
		System.out.println();
	}
}
