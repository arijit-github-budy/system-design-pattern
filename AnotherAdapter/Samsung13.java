package AnotherAdapter;

public class Samsung13  {
    private AndroidCharger androidCharger;

    public Samsung13(AndroidCharger androidCharger){
        this.androidCharger = androidCharger;
    }

    public void chargeAndroid(){
        androidCharger.chargeAndroidPhone();
    }
}
