import java.util.Scanner;

public class Calculator {
    int ch;
    int num1;
    int num2;

    public int addNums(int n1, int n2) {
        return n1 + n2;
    }

    public int subtractNums(int n1, int n2) {
        return n1 - n2;
    }

    public long multiplyNums(int n1, int n2) {
        return (long) n1 * n2;
    }

    public float divNums(int n1, int n2) {
        return (float) n1 / n2;
    }

    public int calcMod(int n1, int n2) {
        return n1 % n2;
    }

    public static void main(String[] args) {
        Calculator c = new Calculator();
        Scanner scan = new Scanner(System.in);

        do {
            System.out.println(
                "\nEnter your choice [1:Addition 2:Subtraction 3:Multiplication 4:Division 5:Modulus 6:Exit]"
            );
            c.ch = scan.nextInt();

            if (c.ch == 6) {
                System.out.println("Exiting Calculator...");
                break;
            }

            System.out.print("Enter first number: ");
            c.num1 = scan.nextInt();

            System.out.print("Enter second number: ");
            c.num2 = scan.nextInt();

            switch (c.ch) {
                case 1:
                    System.out.println("Sum: " + c.addNums(c.num1, c.num2));
                    break;
                case 2:
                    System.out.println("Subtraction: " + c.subtractNums(c.num1, c.num2));
                    break;
                case 3:
                    System.out.println("Product: " + c.multiplyNums(c.num1, c.num2));
                    break;
                case 4:
                    if (c.num2 == 0) {
                        System.out.println("Division by zero is not allowed.");
                    } else {
                        System.out.println("Division: " + c.divNums(c.num1, c.num2));
                    }
                    break;
                case 5:
                    System.out.println("Modulus: " + c.calcMod(c.num1, c.num2));
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        } while (c.ch != 6);

        scan.close();
    }
}
