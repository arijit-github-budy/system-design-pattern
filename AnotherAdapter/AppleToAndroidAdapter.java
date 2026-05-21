package AnotherAdapter;

public class AppleToAndroidAdapter implements AndroidCharger {
    private AppleCharger appleCharger;

    public AppleToAndroidAdapter(AppleCharger appleCharger){
        this.appleCharger = appleCharger;
    }

    @Override
    public void chargeAndroidPhone(){
        appleCharger.chargeIphone();
    }
}
