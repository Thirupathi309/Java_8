package com.java;

import java.util.Arrays;
import java.util.List;

public class EvenPrint {
	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(10, 2, 3, 5, 8, 7, 9, 1, 10);
		numbers.stream().filter(i -> i % 2 == 0).forEach(n -> System.out.print(n + ","));
	}

}
