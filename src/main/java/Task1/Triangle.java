package Task1;

import java.util.Arrays;

public class Triangle {
    private double[] A;
    private double[] B;
    private double[] C;

    public Triangle (double[] A,
                     double[] B,
                     double[] C) {
        if (isValid(A, B, C)) {
            this.A = A;
            this.B = B;
            this.C = C;
        } else throw new IllegalArgumentException("Введены невалидные данные");
    }

    public double sideAB() {
        return distance(A, B);
    }

    public double sideBC() {
        return distance(B, C);
    }

    public double sideAC() {
        return distance(A, C);
    }

    public double getPerimeter() {
        return sideAB() + sideBC() + sideAC();
    }

    public double getArea() {
        double p = getPerimeter() / 2;
        double area = Math.sqrt(p * (p - sideAB()) * (p - sideBC()) * (p - sideAC()));
        return area;
    }

    static boolean isValid(double[] A, double[] B, double[] C) {
        if (A == null || B == null || C == null) {
            return false;
        }
        if (A.length != 2 || B.length != 2 || C.length != 2) {
            return false;
        }
        if (Arrays.equals(A, B) || Arrays.equals(B, C) || Arrays.equals(A, C)) {
            return false;
        }
        // (x1 - x2, y1 - y2); (x1 - x3, y1 - y3)
        if ( Math.abs((A[0]-B[0])*(A[1]-C[1]) - (A[1]-B[1])*(A[0]-C[0])) <= 1e-9 ) {
            return false;
        }
        return true;
    }

    static double distance(double[] coords1, double[] coords2) {
        double dist = Math.hypot(coords1[0] - coords2[0], coords1[1] - coords2[1]);
        return dist;
    }
}
