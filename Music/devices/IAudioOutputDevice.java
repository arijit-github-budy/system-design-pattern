package Music.devices;

import Music.models.Song;

public interface IAudioOutputDevice {
    void playAudio(Song song);
}
