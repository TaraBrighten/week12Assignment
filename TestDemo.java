package com.promineotech;

import java.util.Random;

public class TestDemo {

//Method that is run through JUnit test adding positive ints, 
//otherwise throwing exception	
	
	public int addPositive(int a, int b) {
		
		if (a <= 0 || b <= 0) {
			throw new IllegalArgumentException("Both parameters must be positive.");
		}
		return a + b;
		
	}
//Method that is run through JUnit test that I wrote
//subtracting positive ints, otherwise throwing exception
	
	public int subtractPositive(int x, int y) {
		
		if (x <= 0 || y <= 0) {
			throw new IllegalArgumentException("Both parameters must be positive.");
		}
		return x - y;
	}

//Method that is run through JUnit test squaring a positive int,
// otherwise throwing exception
	public int positiveNumberSquared(int r) {
		
		if(r <= 0) {
			throw new IllegalArgumentException("Parameter must be positive.");
		}
		return r * r;
	
	}
	
	int getRandomInt() {
		Random random = new Random();
		return random.nextInt(10) + 1;
	
	}
	
	int randomNumberSquared() {
		int randomNumber = getRandomInt();
		return randomNumber * randomNumber;
	
	}
	
}