package model;

public class CalculatorModel {

    public double calculate(double num1, double num2, String operator) throws ArithmeticException {

        return switch (operator) {
            case "+" -> num1 + num2;
            case "-" -> num1 - num2;
            case "*" -> num1 * num2;
            case "/" -> {
                if (num2 == 0) throw new ArithmeticException("Divisão por zero");
                yield num1 / num2;
            }
            default -> throw new IllegalArgumentException("Operador inválido: " + operator);
        };
    }
}
