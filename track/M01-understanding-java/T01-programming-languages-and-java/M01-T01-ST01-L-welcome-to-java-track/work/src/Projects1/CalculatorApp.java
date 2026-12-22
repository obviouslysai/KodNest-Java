package Projects1;

public class CalculatorApp {
    public static void main(String[] args) {
        Calculator c1 = new Calculator();
        System.out.println(c1.add(1, 2));
        System.out.println(c1.add(1, 2333.2));
        System.out.println(c1.add(11111.3, 3352));
        System.out.println(c1.add(18967.8768, 2873.89));
        System.out.println(c1.sub(4574, 98743));
        System.out.println(c1.mul(363, 37));
        System.out.println(c1.div(4000000, 55));
    }
}
