package com.johnbenjamincassel.utilities.datastructures;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;

/**
 * Uptrees are handy structures for finding all connected nodes given local pairwise relationships.  
 *
 * @param <T> - we can uptree arbitrary objects
 */
public class Uptree<T> {
	
	HashMap<T,LeaderCell<T>> m_node_to_leader_hash
		= new HashMap<T,LeaderCell<T>>();
	
	/**
	 * addMember adds an element if it isn't listed, without any relationships
	 * @param member
	 */
	public void addMember(T member) {
		if(! m_node_to_leader_hash.containsKey(member)) {
			m_node_to_leader_hash.put(member, new LeaderCell<T>(member));
		}
	}
	
	/**
	 * join - creates a pairwise equivalence relationship between 
	 * @param t_one - first element to join
	 * @param t_two - second element to join
	 */
	public void join(T t_one, T t_two){
		if(m_node_to_leader_hash.containsKey(t_one)) {
			LeaderCell<T> lc_one = getRootCell(t_one);
			if(m_node_to_leader_hash.containsKey(t_two)) { 
				LeaderCell<T> lc_two = getRootCell(t_two);
				if(lc_one.m_leader == lc_two.m_leader) {
					// do nothing
				}
				else if(lc_one.follower_count >= lc_two.follower_count) {
					lc_one.follower_count += lc_two.follower_count;
					if(t_two != lc_two.m_leader) { m_node_to_leader_hash.put(t_two, lc_one); }
					m_node_to_leader_hash.put(lc_two.m_leader, lc_one);
					//System.out.println("set leader of " + lc_two.m_leader + " to " + lc_one.m_leader);
				}
				else {
					lc_two.follower_count += lc_one.follower_count;
					if(t_one != lc_one.m_leader) { m_node_to_leader_hash.put(t_one, lc_two); }
					m_node_to_leader_hash.put(lc_one.m_leader, lc_two);
					//System.out.println("set leader of " + lc_one.m_leader + " to " + lc_two.m_leader);
				}
			}
			else {
				lc_one.follower_count++;
				m_node_to_leader_hash.put(t_two, lc_one);
				//System.out.println("set leader of " + t_two + " to " + lc_one.m_leader);
			}
		}
		else if(m_node_to_leader_hash.containsKey(t_two)) {
			LeaderCell<T> lc = getRootCell(t_two);
			m_node_to_leader_hash.put(t_one, lc);
			lc.follower_count++;
			//System.out.println("set leader of " + t_one + " to " + lc.m_leader);
		}
		else {
			LeaderCell<T> lc = new LeaderCell<T>(t_one);
			lc.follower_count = 2;
			m_node_to_leader_hash.put(t_one, lc);
			//System.out.println("set leader of " + t_one + " to " + lc.m_leader);
			m_node_to_leader_hash.put(t_two, lc);
			//System.out.println("set leader of " + t_two + " to " + lc.m_leader);
		}
	}
	
	/**
	 * isSameGroup tests to see if these two members are transitively joined
	 * @param t_one
	 * @param t_two
	 * @return boolean - was in the same group
	 */
	public boolean inSameGroup(T t_one, T t_two) {
		if(! m_node_to_leader_hash.containsKey(t_one)) { return false; }
		if(! m_node_to_leader_hash.containsKey(t_two)) { return false; }
		return getRootCell(t_one).m_leader == getRootCell(t_two).m_leader;
	}
	
	/**
	 * gets the groups, as hashed by a selected leader element
	 * @return HashToArrayList<T,T> - groups, as hashed by leader
	 */
	public HashToArrayList<T,T> getGroups() {
		HashToArrayList<T,T> m_leader_to_followers 
			= new HashToArrayList<T,T>();
		for(T member : m_node_to_leader_hash.keySet()) {
			T leader = getRootCell(member).m_leader;
			m_leader_to_followers.put(leader, member);
		}
		return m_leader_to_followers;
	}	
	
	private LeaderCell<T> getRootCell(T member) {
		LeaderCell<T> lc = m_node_to_leader_hash.get(member);
		if(lc.m_leader != member) {
			lc = getRootCell(lc.m_leader);
			m_node_to_leader_hash.put(member, lc);
			// System.out.println("set leader of " + member + " to " + lc.m_leader);
		}
		return lc;
	}
	
	class LeaderCell<T2> {
		T2 m_leader;
		int follower_count;
		
		public LeaderCell(T2 leader) {
			m_leader = leader;
			follower_count = 1;
		}
	}
	
	public static void main(String[] args) {
		Uptree<Integer> int_uptree = new Uptree<Integer>();
		for(int i = 1;i < 40;i++) {
			if(i % 4 == 0) { int_uptree.join(i, i + 2); }
			else if(i % 2 == 0) { } // do nothing
			else if(i % 3 == 0) { int_uptree.join(i, i + 6); }
		}
		for(Map.Entry<Integer,ArrayList<Integer>> entry : int_uptree.getGroups().entrySet()) {
			System.out.print(entry.getKey() + ": ");
			for(Integer value : new TreeSet<Integer>(entry.getValue())) {
				System.out.print(value + " ");
			}
			System.out.println();
		}
		System.out.println();
		for(int i = 1;i < 40;i++) { 
			if(i % 4 == 0) { int_uptree.join(i, i + 4); }
		}
		for(Map.Entry<Integer,ArrayList<Integer>> entry : int_uptree.getGroups().entrySet()) {
			System.out.print(entry.getKey() + ": ");
			for(Integer value : new TreeSet<Integer>(entry.getValue())) {
				System.out.print(value + " ");
			}
			System.out.println();
		}
	}
}
