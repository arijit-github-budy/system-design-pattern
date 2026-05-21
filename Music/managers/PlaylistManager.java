package Music.managers;

import java.util.HashMap;
import java.util.Map;

import Music.models.Playlist;
import Music.models.Song;

public class PlaylistManager {
    private static PlaylistManager instance=null;
    private Map<String, Playlist> playlists;

    private PlaylistManager(){
        this.playlists = new HashMap<>();
    }
    
    public static PlaylistManager getInstance(){
        if(instance == null){
            instance = new PlaylistManager();
        }

        return instance;
    }

    public void createPlaylist(String name){
        playlists.put(name, new Playlist(name));
    }

    public void addSongToPlaylist(String playlistName, Song song){
        if(!playlists.containsKey(playlistName)){
             throw new RuntimeException("Playlist \"" + playlistName + "\" not found.");
        }

        playlists.get(playlistName).addSongToPlaylist(song);
    }

    public Playlist getPlaylist(String playlistName){
        if(!playlists.containsKey(playlistName)){
             throw new RuntimeException("Playlist \"" + playlistName + "\" not found.");
        }

        return playlists.get(playlistName);
    }
}
