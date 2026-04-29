/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */



/**
 *
 * @author Oleg
 */
public class RecIntegral implements java.io.Serializable {
    private static final long serialVersionUID = 1L;

    private double a, b, h;
    private Double result; // может быть null

    // Проверка диапазона
    private boolean isValid(double value) {
        return value >= 0.000001 && value <= 1000000;
    }

    // Конструктор
    public RecIntegral(double a, double b, double h) throws InvalidRangeException {

        if (!isValid(a) || !isValid(b) || !isValid(h)) {
            throw new InvalidRangeException(
                "Значения должны быть в диапазоне от 0.000001 до 1000000"
            );
        }

        this.a = a;
        this.b = b;
        this.h = h;
    }

    // Проверка на символы
    public static double parseAndValidate(String value) throws InvalidRangeException {

        if (value == null || value.isEmpty()) {
            throw new InvalidRangeException("Пустое значение");
        }

        if (!value.matches("[-+]?[0-9]+([.,][0-9]+)?")) {
            throw new InvalidRangeException("Допустимы только числовые значения");
        }

        value = value.replace(',', '.');

        double parsedValue = Double.parseDouble(value);
        return parsedValue;
    }
    // Вычисление
    public void calculate() {
        result = IntegralCalculator.integrateTan(a, b, h);
    }

    // Getters
    public double getA() { return a; }
    public double getB() { return b; }
    public double getH() { return h; }
    public Double getResult() { return result; }

    // Setters
    public void setA(double a) { this.a = a; }
    public void setB(double b) { this.b = b; }
    public void setH(double h) { this.h = h; }

    // ВЛОЖЕННЫЙ КЛАСС: КАЛЬКУЛЯТОР ИНТЕГРАЛА

    public static class IntegralCalculator {

        public static double integrateTan(double a, double b, double h) {
            double sum = 0.0;

            for (double x = a; x < b; x += h) {
                double xNext = (x + h < b) ? (x + h) : b;

                double f1 = Math.exp(-x) * Math.sin(x);
                double f2 = Math.exp(-xNext) * Math.sin(xNext);

                sum += (f1 + f2) / 2 * (xNext - x);
            }

            return sum;
        }
    }

    // ВЛОЖЕННЫЙ КЛАСС: ИСКЛЮЧЕНИЕ

    public static class InvalidRangeException extends Exception {

        public InvalidRangeException(String message) {
            super(message);
        }
    }
    public void setResult(Double result) {
        this.result = result;
    }
}
