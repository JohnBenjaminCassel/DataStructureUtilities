package com.johnbenjamincassel.utilities.datastructures;

import junit.framework.Assert;

import org.junit.Test;

public class HashToHashSetTests {

	@Test
	public void hashEqualityTest() {
		HashToHashSet<String,Integer> h_one
			= new HashToHashSet<String,Integer>();
		HashToHashSet<String,Integer> h_two
			= new HashToHashSet<String,Integer>();
		h_one.put("a",1);
		h_two.put("a",1);
		h_one.put("b",1);
		h_two.put("b",1);
		h_one.put("a",3);
		h_two.put("a",3);
		Assert.assertEquals(h_one, h_two);
	}
	
}
