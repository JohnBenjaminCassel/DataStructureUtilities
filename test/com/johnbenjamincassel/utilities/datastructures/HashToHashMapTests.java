package com.johnbenjamincassel.utilities.datastructures;

import junit.framework.Assert;

import org.junit.Test;

public class HashToHashMapTests {

	@Test
	public void hashEqualityTest() {
		HashToHashMap<String,Integer,String> h_one
			= new HashToHashMap<String,Integer,String>();
		HashToHashMap<String,Integer,String> h_two
			= new HashToHashMap<String,Integer,String>();
		h_one.put("a",1, "b");
		h_two.put("a",1, "b");
		Assert.assertEquals(h_one, h_two);
	}
	
}
