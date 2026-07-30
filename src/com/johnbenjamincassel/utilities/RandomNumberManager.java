package com.johnbenjamincassel.utilities;

import java.util.HashMap;
import java.util.Random;

public class RandomNumberManager {
	HashMap<String, Random> m_random_hash
		= new HashMap<String, Random>();
	HashMap<String, Long> m_generator_seed
		= new HashMap<String, Long>();
	long seed_offset = 1;
	
	public Random getRandom(String name) {
		if(! m_random_hash.containsKey(name)) {
			Random r = new Random();
			long current_time = System.currentTimeMillis();
			m_generator_seed.put(name, current_time);
			r.setSeed(current_time+seed_offset);
			seed_offset++;
			m_random_hash.put(name, r);
		}
		return m_random_hash.get(name);
	}
	
	public void resetToSeed(String name) {
		Random r = getRandom(name);
		Long current_time = m_generator_seed.get(name);
		r.setSeed(current_time);
	}
	
	public void resetAllToSeed() {
		for(String name : m_random_hash.keySet()) {
			resetToSeed(name);
		}
	}
}
