package com.johnbenjamincassel.utilities.datastructures;

import java.util.HashSet;

public class Poset<T> {

	OneTypeHashToHashSet<T> m_dominates 
		= new OneTypeHashToHashSet<T>();
	
	
	
	
	public boolean doesDominate(T dominator, T candidate_dominated) {
		return m_dominates.getTransitively(dominator).contains(candidate_dominated);
	}
	
	public T getFirst(T t_one, T t_two) {
		if(doesDominate(t_one, t_two)) { return t_one; }
		return doesDominate(t_two, t_one) ? t_two : null;
	}
	
	public void assertDominates(T dominator, T dominated) {
		if(doesDominate(dominated, dominator)) {
			throw new RuntimeException("Assert fails, dominated already dominates dominator");
		}
		m_dominates.put(dominator, dominated);
	}
	
	public HashSet<T> getDominatedItems(T candidate, HashSet<T> items) {
		HashSet<T> dominated = m_dominates.getTransitively(candidate);
		dominated.retainAll(items);
		return dominated;
	}
	
	public HashSet<T> getDominatingItems(T candidate, HashSet<T> items) { 
		HashSet<T> dominating = new HashSet<T>();
		for(T item : items) { 
			if(doesDominate(item, candidate)) { dominating.add(item); } 
		}
		return dominating;
	}
	
	public void addNew(T item) {
		for(T leaf : m_dominates.getLeaves(item)) {
			m_dominates.put(leaf, item);
		}
	}
}
