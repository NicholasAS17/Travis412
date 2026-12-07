package travis_ci_tutorial_java;

import java.util.*;

import static org.junit.Assert.*;
import org.junit.*;

public class SimpleCalculatorTest {
	@Test
	public void testAdd() {
		SimpleCalculator calc = new SimpleCalculator();
		assertEquals(calc.add(1, 1), 2);
	}

	@Test
	public void testMinus() {
		SimpleCalculator calc = new SimpleCalculator();
		assertEquals(2, calc.minus(5, 3));
	}

	@Test
	public void testMultiply() {
		SimpleCalculator calc = new SimpleCalculator();
		assertEquals(15, calc.multiply(5, 3));
	}

	@Test
	public void testDivide() {
		SimpleCalculator calc = new SimpleCalculator();
		assertEquals(3, calc.divide(6, 2));
	}

	@Test(expected = IllegalArgumentException.class)
	public void testDivideByZeroThrowsException() {
		SimpleCalculator calc = new SimpleCalculator();
		calc.divide(5, 0);
	}
}
