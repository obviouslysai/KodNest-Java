package ClassAndObjects;

public class Mobile1 {
    public static void main(String[] args) {
        Moblie m1 = new Moblie();
        m1.brand = "Samsung";
        m1.model = "S24 Ultra";
        m1.price = 95999.999;
        m1.batteryPercentage = 84;
        m1.is5G = true;
        m1.makeCall();
        m1.sendMessage();
        m1.playMusic();
        m1.chargeMobile();
        m1.displayDetails();
    }
}
