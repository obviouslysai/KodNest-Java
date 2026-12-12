package MethodOverload;

public class CalculateApp {
    public static void main(String[] args) {
        Addition ad = new Addition();
        System.out.println(ad.add(10, 40));
        System.out.println(ad.add(5.5, 6.5));
        System.out.println(ad.add(1.5, 45.8, 87.9));
        System.out.println(ad.add(4, 5.8));
    }
}
