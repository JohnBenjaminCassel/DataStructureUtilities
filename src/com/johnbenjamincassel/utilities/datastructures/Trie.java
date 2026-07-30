package com.johnbenjamincassel.utilities.datastructures;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedList;
import java.util.TreeSet;


/**
 * Trie here functions as a character-wise trie index from a String to the class parameterized by T 
 * @param <T>
 */
public class Trie<T> {
	
	TrieNode<T> m_root_node;
	char[] m_alphabet;
	int m_size = 0;
	
	public Trie() {
		TreeSet<Character> alphabet = new TreeSet<Character>();
		char c = 1;
		while(c <= '}') {
			alphabet.add(c);
			c++;
		}
	
		m_alphabet = new char[alphabet.size()];
		int i = 0;
		for(Character letter :  m_alphabet) {
			m_alphabet[i] = letter;
			i++;
		}
		m_root_node = new TrieNode((char) 0, null);
	}
	
	public void expandByVocabulary(Collection<String> vocab) {
		TreeSet<Character> new_alphabet = new TreeSet<Character>();
		for(String s : vocab) { 
			new_alphabet.addAll(findNewAlphabetInString(s)); 
		}
		if(! new_alphabet.isEmpty()) { handleNewAlphabet(new_alphabet); }
		for(String s : vocab) { getNodeForString(s); }
	}
	

	
	private void handleNewAlphabet(TreeSet<Character> alphabet) {
		for(char c : m_alphabet) { alphabet.add(c); }
		m_alphabet = new char[alphabet.size()];
		int i = 0;
		for(Character c : alphabet) {
			m_alphabet[i] = c.charValue();
			i++;
		}
		LinkedList<TrieNode> alignment_list = new LinkedList<TrieNode>();
		alignment_list.add(m_root_node);
		while(! alignment_list.isEmpty()) {
			TrieNode node = alignment_list.poll();
			node.alignChildrenToNewAlphabet();
			for(TrieNode child : node.m_children) {
				if(child == null) { continue; }
				alignment_list.add(child);
			}
		}
	}
	
	public ArrayList<String> keySet() {
		ArrayList<String> keys = new ArrayList<String>();
		m_root_node.getNodesWithPayload(keys);
		return keys;
		
	}
	
	public ArrayList<T> valuesInOrder() {
		ArrayList<T> values = new ArrayList<T>();
		// can optimize this if necessary
		for(String key : keySet()) {
			values.add(getPayloadByString(key));
		}
		return values;
	}
	
	public T getPayloadByString(String s) {
		return getNodeForString(s).getPayload();
	}
	
	public T setIfNotFound(String s, T payload) {
		TreeSet<Character> new_alphabet = findNewAlphabetInString(s);
		if(! new_alphabet.isEmpty()) { handleNewAlphabet(new_alphabet); }
		TrieNode<T> node = getNodeForString(s);
		T found_payload = node.getPayload();
		if(found_payload == null) {
			node.setPayload(payload);
			m_size++;
			return payload;
		}
		return found_payload;
	}
	
	public void addByString(String s, T payload) {
		TreeSet<Character> new_alphabet = findNewAlphabetInString(s);
		if(! new_alphabet.isEmpty()) { handleNewAlphabet(new_alphabet); }
		TrieNode<T> node = getNodeForString(s);
		if(node.getPayload() != null) { m_size--;}
		if(payload != null) { m_size++; }
		node.setPayload(payload);
	}
	
	private TreeSet<Character> findNewAlphabetInString(String s) {
		TreeSet<Character> new_alphabet = new TreeSet<Character>();
		for(int i = 0;i < s.length();i++) { 
			Character candidate = s.charAt(i);
			if(Arrays.binarySearch(m_alphabet, candidate.charValue()) < 0) {
				new_alphabet.add(candidate);
			}
		}
		return new_alphabet;
	}
	
	private TrieNode<T> getNodeForString(String s) {
		TrieNode<T> node = m_root_node;
		for(int i = 0;i < s.length();i++) {
			char c =  s.charAt(i);
			int alpha_pos = Arrays.binarySearch(m_alphabet,c);
			if(alpha_pos < 0) { return null; }
			if(node.m_children[alpha_pos] == null) {
				node.m_children[alpha_pos] = new TrieNode(c, node);
			}
			node = node.m_children[alpha_pos];
		}
		return node;
	}
	
	class TrieNode<T> {
		TrieNode<T> m_parent;
		char m_start_char;
		T m_payload = null;
		
		TrieNode<T>[] m_children = new TrieNode[m_alphabet.length];
		
		public TrieNode(char start_char, TrieNode<T> parent) {
			m_start_char = start_char;
			m_parent = parent;
		}

		public T getPayload() { return m_payload; }

		public void getNodesWithPayload(ArrayList<String> keys) {
			getNodesWithPayload(keys, "");
		}
		
		protected void getNodesWithPayload(ArrayList<String> keys, String prefix) {
			String my_string = prefix;
			if(this != m_root_node) { my_string += m_start_char; }
			if(m_payload != null) {
				keys.add(my_string);
			}
			for(TrieNode child : m_children) {
				if(child == null) { continue; }
				child.getNodesWithPayload(keys, my_string);
			}
		}

		public void setPayload(T payload) {
			m_payload = payload;
		}

		public void alignChildrenToNewAlphabet() {
			TrieNode<T>[] old_child_positions = m_children;
			m_children = new TrieNode[m_alphabet.length];
			int old_index = 0;
			int new_index = 0;
			while(old_index < old_child_positions.length) {
				if(old_child_positions[old_index] == null) {
					old_index++;
				}
				else if(old_child_positions[old_index].m_start_char == m_alphabet[new_index]) {
					m_children[new_index] = old_child_positions[old_index];
					old_index++;
					new_index++;
				}
				else if(old_child_positions[old_index].m_start_char > m_alphabet[new_index]) {
					m_children[new_index] = null;
					new_index++;
				}
				else {
					throw new RuntimeException("This shouldn't happen");
				}
			}
			while(new_index < m_children.length) {
				m_children[new_index] = null;
				new_index++;
			}
		}
		
		public void debugPrintTree(String prefix) {
			String current_label = "";
			if(this != m_root_node) {
				current_label = prefix + this.m_start_char;
				System.out.println(current_label);
			}
			for(TrieNode child : m_children) {
				if(child == null) { continue; }
				child.debugPrintTree(current_label);
			}
		}
	}	
	
	public static void main(String[] args) {
		Trie<Integer> int_trie = new Trie<Integer>();
		ArrayList<String> vocab = new ArrayList<String>();
		for(String s : new String[]{"dove", "dovish", "hawk", "hawkish", "5"}) {
			vocab.add(s);
		}
		int_trie.expandByVocabulary(vocab);
		int_trie.addByString("42", 42);
		int_trie.addByString("57", 57);
		int_trie.addByString("dove", 1);
		for(String key : int_trie.keySet()) {
			System.out.print(key + " ");
		}
		System.out.println();
	}
}
