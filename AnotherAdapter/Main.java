package AnotherAdapter;

public class Main {
    public static void main(String[] args) {
        System.out.println("Charging program has been started.");
        // AppleCharger charger = new AppleChargerAp();
        AppleCharger charger = new AdapterCharger(new AndroidChargerAn());
        Iphone13 iphone13 = new Iphone13(charger);
        iphone13.chargeIphone();

        AndroidCharger androidCharger = new AppleToAndroidAdapter(new AppleChargerAp());
        Samsung13 samsung13 = new Samsung13(androidCharger);
        samsung13.chargeAndroid();

        // AndroidCharger androidCharger = new AndroidChargerAn();
        // Samsung13 samsung13 = new Samsung13(androidCharger);
        // samsung13.chargeAndroid();
    }
}
