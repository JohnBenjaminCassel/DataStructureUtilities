package com.johnbenjamincassel.utilities.generators;

import java.util.HashMap;

import com.johnbenjamincassel.utilities.datastructures.HashToHashMap;

public class StateMachine {
	
	HashMap<Character, Integer> m_start_transitions;
	
	HashToHashMap<Integer, Character, Integer> m_transitions
		= new HashToHashMap<Integer, Character, Integer>();
	
	public void addTransition(int source, int target, char input) {
		m_transitions.put(source, input, target);
	}
	
	public void addStartTransition(char input, int target) {
		m_start_transitions.put(input, target);	
	}
	
	public void generateEmbeddedReberGrammar() {
		addStartTransition('B',1);
		addTransition(1, 2, 'T');
		addTransition(2, 3, 'B');
		generateReberGrammar(3);
	}
	
	public void generateReberGrammar(int i) {
		addTransition(i, i+1, 'T');
		addTransition(i+1,i+1,'S');
		addTransition(i+1,i+2,'X');
		addTransition(i+2,i+3, 'X');
		addTransition(i,i+3,'P');
		addTransition(i+3,i+3,'T');
		addTransition(i+3,i+4, 'V');
		addTransition(i+4, i+5,'P');
		addTransition(5,8,'S');
		addTransition(7,8,'V');
		addTransition(8,9,'E');
	}
	
}
