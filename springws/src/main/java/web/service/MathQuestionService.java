package web.service;

public class MathQuestionService {

	public static double q1Addition(String number1, String number2) {
		return convertToDouble(number1) + convertToDouble(number2);
	}

	public static double q2Subtraction(String number1, String number2) {
		return convertToDouble(number1) - convertToDouble(number2);
	}

	public static double q3Multiplication(String number1, String number2) {
		return convertToDouble(number1) * convertToDouble(number2);
	}

	private static double convertToDouble(String value) {
		if (value == null || value.trim().isEmpty()) {
			return 0.0;
		}

		try {
			return Double.valueOf(value.trim());
		} catch (NumberFormatException e) {
			return 0.0;
		}
	}
}