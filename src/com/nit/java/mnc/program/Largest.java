package com.nit.java.mnc.program;

import java.util.Arrays;
import java.util.List;

public class Largest
{
	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(10, 50, 30, 80, 4,44,44,22,60);

		Integer max = list.stream()
		        .max(Integer::compareTo)
		        .orElse(null);

		System.out.println(max);
	}
	
}
