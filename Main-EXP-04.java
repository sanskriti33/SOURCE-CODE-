public class Main {
    public static void main(String[] args) {
        try {
            Vector v1 = new Vector(new double[]{7.0, 8.0});
            Vector v2 = new Vector(new double[]{2.0, 5.0});

            System.out.print("Vector 1: ");
            v1.print();

            System.out.print("Vector 2: ");
            v2.print();

            Vector sum = Vector.add(v1, v2);
            System.out.print("Addition Result: ");
            sum.print();

            Vector diff = Vector.subtract(v1, v2);
            System.out.print("Subtraction Result: ");
            diff.print();

            Vector v3 = new Vector(new double[]{4.0, -2.0, 6.0});
            Vector v4 = new Vector(new double[]{1.0, 3.0, -5.0});

            System.out.print("\nVector 3: ");
            v3.print();

            System.out.print("Vector 4: ");
            v4.print();

            double dot1 = Vector.dotProduct(v3, v4);
            System.out.println("Dot Product (v3 . v4) = " + dot1);

            double selfDot = Vector.dotProduct(v3, v3);
            System.out.println("Self Dot Product (v3 . v3) = " + selfDot);
        } catch (InvalidVectorSizeException | DimensionMismatchException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            Vector invalid1 = new Vector(new double[]{9, 8, 7, 6});
        } catch (InvalidVectorSizeException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            Vector invalid2 = new Vector(new double[]{11});
        } catch (InvalidVectorSizeException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            Vector a = new Vector(new double[]{9.0, 1.0});
            Vector b = new Vector(new double[]{2.0, 4.0, 6.0});
            Vector result = Vector.add(a, b);
        } catch (InvalidVectorSizeException | DimensionMismatchException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            Vector x = new Vector(new double[]{15.0, 25.0});
            Vector y = new Vector(new double[]{3.0, 6.0, 9.0});
            Vector result = Vector.subtract(x, y);
        } catch (InvalidVectorSizeException | DimensionMismatchException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            Vector p = new Vector(new double[]{6.0, 12.0});
            Vector q = new Vector(new double[]{1.0, 2.0, 3.0});
            double result = Vector.dotProduct(p, q);
        } catch (InvalidVectorSizeException | DimensionMismatchException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            Vector m = new Vector(new double[]{8.0, 16.0, 24.0});
            Vector n = new Vector(new double[]{2.0, 4.0, 6.0});

            System.out.print("\nVector M: ");
            m.print();

            System.out.print("Vector N: ");
            n.print();

            Vector result = Vector.add(m, n);
            System.out.print("M + N: ");
            result.print();
        } catch (InvalidVectorSizeException | DimensionMismatchException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            Vector r = new Vector(new double[]{-3.0, 9.0});
            Vector s = new Vector(new double[]{4.0, -7.0});

            System.out.print("\nVector R: ");
            r.print();

            System.out.print("Vector S: ");
            s.print();

            Vector result = Vector.add(r, s);
            System.out.print("R + S: ");
            result.print();

            double dot = Vector.dotProduct(r, s);
            System.out.println("R . S = " + dot);
        } catch (InvalidVectorSizeException | DimensionMismatchException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            Vector zero = new Vector(new double[]{0.0, 0.0});
            Vector value = new Vector(new double[]{12.0, 18.0});

            System.out.print("\nZero Vector: ");
            zero.print();

            System.out.print("Value Vector: ");
            value.print();

            Vector result = Vector.add(zero, value);
            System.out.print("Result: ");
            result.print();

            double dot = Vector.dotProduct(value, zero);
            System.out.println("Value . Zero = " + dot);
        } catch (InvalidVectorSizeException | DimensionMismatchException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
