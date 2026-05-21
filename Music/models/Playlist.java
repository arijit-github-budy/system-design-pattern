package Music.models;

import java.util.ArrayList;
import java.util.List;

public class Playlist {
    private String playlistName;
    private List<Song>songList;

    public Playlist(String name){
        this.playlistName = name;
        songList = new ArrayList<>();
    }

    public String getPlayListName(){
        return this.playlistName;
    }

    public List<Song> getSongs(){
        return this.songList;
    }

    public int getSize(){
        return this.songList.size();
    }

    public void addSongToPlaylist(Song song){
        if (song == null) {
            throw new RuntimeException("Cannot add null song to playlist.");
        }

        this.songList.add(song);
    }
}
