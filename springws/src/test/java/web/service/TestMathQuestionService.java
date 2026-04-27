package web.service;

import org.junit.Assert;
import org.junit.Test;

import web.service.MathQuestionService;

import org.junit.Test;

public class TestMathQuestionService {

	@Test
	public void testQ1AdditionValidNumbers() {
		double result = MathQuestionService.q1Addition("5", "3");
		Assert.assertEquals(8.0, result, 0.01);
	}

	@Test
	public void testQ1AdditionEmptyNumber() {
		double result = MathQuestionService.q1Addition("", "3");
		Assert.assertEquals(3.0, result, 0.01);
	}

	@Test
	public void testQ1AdditionInvalidNumber() {
		double result = MathQuestionService.q1Addition("abc", "3");
		Assert.assertEquals(3.0, result, 0.01);
	}

	@Test
	public void testQ2SubtractionValidNumbers() {
		double result = MathQuestionService.q2Subtraction("10", "4");
		Assert.assertEquals(6.0, result, 0.01);
	}

	@Test
	public void testQ2SubtractionEmptyNumber() {
		double result = MathQuestionService.q2Subtraction("", "4");
		Assert.assertEquals(-4.0, result, 0.01);
	}

	@Test
	public void testQ3MultiplicationValidNumbers() {
		double result = MathQuestionService.q3Multiplication("6", "4");
		Assert.assertEquals(24.0, result, 0.01);
	}

	@Test
	public void testQ3MultiplicationEmptyNumber() {
		double result = MathQuestionService.q3Multiplication("", "4");
		Assert.assertEquals(0.0, result, 0.01);
	}
}