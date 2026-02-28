package Lab_Assignment;
@FunctionalInterface
interface ArithmeticOperation {
    double operate(double a, double b);
}

public class ArithmeticOp {
    public static void main(String[] args) {
        ArithmeticOperation add = (a, b) -> a + b;
        ArithmeticOperation sub = (a, b) -> a - b;
        ArithmeticOperation mul = (a, b) -> a * b;
        ArithmeticOperation div = (a, b) -> a / b;

        double x = 20;
        double y = 10;

        System.out.println(add.operate(x, y));
        System.out.println(sub.operate(x, y));
        System.out.println(mul.operate(x, y));
        System.out.println(div.operate(x, y));
    }

}
