package Music.startegies;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import java.util.Random;

import Music.models.Song;
import Music.models.Playlist;

public class RandomPlayStrategy implements PlayStrategy {

    private Playlist currentPlaylists;
    private List<Song> remainingSongs;
    private Stack<Song> history;
    private Random random;

    public RandomPlayStrategy() {
        currentPlaylists = null;
    }

    @Override
    public void setPlaylist(Playlist playlist) {
        currentPlaylists = playlist;

        remainingSongs = new ArrayList<>(currentPlaylists.getSongs());
        history = new Stack<>();
    }

    @Override
    public boolean hasNext() {
        return currentPlaylists != null && !remainingSongs.isEmpty();
    }

    @Override
    public boolean hasPrevious() {
        return remainingSongs.size() > 0;
    }

    @Override
    public Song next() {
        if (currentPlaylists == null || currentPlaylists.getSize() == 0) {
            throw new RuntimeException("No playlist loaded or playlist is empty.");
        }
        if (remainingSongs.isEmpty()) {
            throw new RuntimeException("No songs left to play");
        }

        int idx = random.nextInt(remainingSongs.size());
        Song selectedSong = remainingSongs.get(idx);

        int lastIndex = remainingSongs.size() - 1;

        remainingSongs.set(idx, remainingSongs.get(lastIndex));
        remainingSongs.remove(lastIndex);

        history.push(selectedSong);

        return selectedSong;
    }

    @Override
    public Song previous() {
       if (history.isEmpty()) {
            throw new RuntimeException("No previous song available.");
        }

        Song song = history.pop();
        return song;
    }
}
