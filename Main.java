class calculator {
    int a, b;

    calculator(int x, int y) {
        a = x;
        b = y;
    }
    int add() {
        return a + b;
    }
    int multiply() {
        return a * b;
    }
}
public class Main{
    public static void main(String[] args) {
        calculator calc = new calculator(10, 20);

        System.out.println("Addition:" +calc.add());
        System.out.println("multiplication:" +calc.multiply());
    }
}