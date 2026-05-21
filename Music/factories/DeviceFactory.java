package Music.factories;

import Music.enums.DeviceTypes;
import Music.devices.IAudioOutputDevice;
import Music.devices.BluetoothSpeakerAdapter;
import Music.devices.WiredSpeakerAdapter;
import Music.devices.HeadphonesAdapter;
import Music.external.BluetoothSpeakerAPI;
import Music.external.HeadphonesAPI;
import Music.external.WiredSpeakerAPI;

public class DeviceFactory {
    public static IAudioOutputDevice createDevice(DeviceTypes dt){
        switch (dt) {
            case BLUETOOTH:
                return new BluetoothSpeakerAdapter(new BluetoothSpeakerAPI());
            case WIRED:
                return new WiredSpeakerAdapter(new WiredSpeakerAPI());
            case HEADPHONES:
            default:
                return new HeadphonesAdapter(new HeadphonesAPI());
        }
    }
}
