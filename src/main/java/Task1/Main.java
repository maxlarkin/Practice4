package Task1;

public class Main {
    public static void main(String[] args) {
        Triangle triangle1 = new Triangle(new double[] {14.23, 12.67},
                                         new double[] {1.22, 2.87},
                                         new double[] {25.92, 2.34});

        Triangle triangle2 = new Triangle(
                new double[] {0, 0},
                new double[] {4, 0},
                new double[] {0, 3}
        );

        System.out.println("AB:" + triangle1.sideAB());
        System.out.println("BC:" + triangle1.sideBC());
        System.out.println("AC:" + triangle1.sideAC());
        System.out.println("Perimeter:" + triangle1.getPerimeter());
        System.out.println("Area: " + triangle1.getArea());
        System.out.println();

        System.out.println("AB:" + triangle2.sideAB());
        System.out.println("BC:" + triangle2.sideBC());
        System.out.println("AC:" + triangle2.sideAC());
        System.out.println("Perimeter:" + triangle2.getPerimeter());
        System.out.println("Area: " + triangle2.getArea());

    }
}
