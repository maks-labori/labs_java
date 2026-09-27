package org.example;

public class MathOperations {
    public int add(int x, int y) {
        return x + y;
    }

    public int subtract(int x, int y) {
        return x - y;
    }

    public int multiply(int x, int y) {
        return x * y;
    }

    public double divide(int x, int y) {
        return ((double) x / y);
    }

    public int findMax(int x, int y) {
        if (x > y) {
            return x;
        }
        return y;
    }

    public int squareArea(int side) {
        return side * side;
    }

    public int squarePerimeter(int side) {
        return 4 * side;
    }

    public double findHypotenuse(double x, double y) {
        if (x <= 0 || y <= 0) {
            return 0.0;
        }
        return Math.sqrt(x * x + y * y);
    }

    public double calculatePercentage(double part, double total) {
        if (part <= 0 || total <= 0) {
            return 0.0;
        }
        return (part / total) * 100;
    }

}
