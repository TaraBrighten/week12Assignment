package com.promineotech;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.params.provider.Arguments.arguments;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.spy;

import java.util.stream.Stream;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;

class TestDemoJUnitTest {

	private TestDemo testDemo;
	
	@BeforeEach
	void setUp() throws Exception {
		testDemo = new TestDemo();
	
	}
	
//Test that inserts numbers below into parameters, and shows if the statement is correct	
	@ParameterizedTest 
	@MethodSource("com.promineotech.TestDemoJUnitTest#argumentsForAddPositive")


	void assertThatTwoPositiveNumbersAreAddedCorrectly(int a, int b, int expected, boolean expectException) {
	
//method inserts real data then checks if statement is true, 
//otherwise throws exception, then checks that it's the correct exception
		if(!expectException) {
			assertThat(testDemo.addPositive(a, b)).isEqualTo(expected);

		} else {
			assertThatThrownBy(() ->
				testDemo.addPositive(a,b))
					.isInstanceOf(IllegalArgumentException.class);
		}
	}
	
//arguments that run through parameterized test with solid data
//that should come out correctly in JUnit test to show whether
//test can be completed with sum of numbers or throw exception
//because at least one number is 0 or negative
	public static Stream<Arguments> argumentsForAddPositive() { 
		return Stream.of(
	                arguments(1, 2, 3, false),
	                arguments(0, 10, 10, true),
	                arguments(-8, 7, 7, true),
	                arguments(100, 200, 300, false)
	        );
	}

// tests that once numbers are seen to be positive, 
//the addition is correct	
	@Test
	void assertThatPairsOfPositiveNumbersAreAddedCorrectly() {
	
		TestDemo testDemo = new TestDemo();
		
		assertThat(testDemo.addPositive(4, 5)).isEqualTo(9);
		assertThat(testDemo.addPositive(40,50)).isEqualTo(90);
		assertThat(testDemo.addPositive(12, 42)).isEqualTo(54);
	}

//Test that I created- similar to original, but subtracts instead adds
	@ParameterizedTest 
	@MethodSource("com.promineotech.TestDemoJUnitTest#argumentsForAddPositive")

//Method that finds if both ints are positive, otherwise throws exception	
	void assertThatTwoPositiveNumbersAreSubtractedCorrectly(int x, int y, int expected, boolean expectException) {
		
		if(!expectException) {
			assertThat(testDemo.addPositive(x, y)).isEqualTo(expected);

		} else {
			assertThatThrownBy(() ->
				testDemo.subtractPositive(x,y))
					.isInstanceOf(IllegalArgumentException.class);
		}
	}

//Method that tests that the subtraction is correct	
	public static Stream<Arguments> argumentsForSubtractPositive() { 
		return Stream.of(
	                arguments(10, 8, 2, false),
	                arguments(3, -4, -1, true),
	                arguments(8, 0, 8, true),
	                arguments(45, 50, -5, false)
	        );
	}
	
	@Test
	void assertThatPairsOfPositiveNumbersAreSubtractedCorrectly() {
	
		TestDemo testDemo = new TestDemo();
		
		assertThat(testDemo.subtractPositive(67, 10)).isEqualTo(57);
		assertThat(testDemo.subtractPositive(3,1)).isEqualTo(2);
		assertThat(testDemo.subtractPositive(42, 42)).isEqualTo(0);
	}	

//Method that inserts 5 into random int to test if method works
	@Test
	void assertThatNumberSquaredIsCorrect() {
		TestDemo mockDemo = spy(testDemo);
		
		doReturn(5).when(mockDemo).getRandomInt();
		
		int fiveSquared = mockDemo.randomNumberSquared();
		assertThat(fiveSquared).isEqualTo(25);
	}

}
	
	