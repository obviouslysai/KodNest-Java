package ClassAndObjects;

public class Moblie {
    String brand;
    String model;
    double price;
    int batteryPercentage;
    boolean is5G;

    public void makeCall() {
        System.out.println("Making a Call");
    }

    public void sendMessage() {
        System.out.println("Sending a Message");
    }

    public void playMusic() {
        System.out.println("Playing Music");
    }

    public void chargeMobile() {
        batteryPercentage += 10;
        System.out.println("Batter Percentage: " + batteryPercentage);
    }

    public void displayDetails() {
        System.out.println("Mobile Brand: " + brand);
        System.out.println("Mobile Model: " + model);
        System.out.println("Moblie Price: " + price);
        System.out.println("Mobile Battery Percentage: " + batteryPercentage);
        System.out.println("Mobile 5G support: " + is5G);
    }
}
