package Music.startegies;

import Music.models.Playlist;
import Music.models.Song;

public class SequentialPlayStrategy implements PlayStrategy {
    
    private Playlist currentPlaylists;
    private int currentIndex;

    public SequentialPlayStrategy(){
        currentPlaylists = null;
        currentIndex = -1;
    }

    @Override
    public void setPlaylist(Playlist playlist){
        currentPlaylists = playlist;
        currentIndex = -1;
    }

    @Override
    public boolean hasNext(){
        return currentPlaylists != null && currentIndex + 1 < currentPlaylists.getSize();
    }

    @Override
    public boolean hasPrevious(){
        return currentIndex - 1 > 0;
    }

    @Override
    public Song next(){
        if(currentPlaylists == null || currentPlaylists.getSize() == 0){
             throw new RuntimeException("No playlist loaded or playlist is empty.");
        }

        currentIndex += 1;

        return currentPlaylists.getSongs().get(currentIndex);
    }

    @Override
    public Song previous(){
        if(currentPlaylists == null || currentPlaylists.getSize() == 0){
             throw new RuntimeException("No playlist loaded or playlist is empty.");
        }

        currentIndex -= 1;

        return currentPlaylists.getSongs().get(currentIndex);
    }
}
