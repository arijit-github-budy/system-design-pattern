package Music.startegies;

import Music.models.Playlist;
import Music.models.Song;

interface PlayStrategy {
    void setPlaylist(Playlist playlist);
    boolean hasNext();
    Song next();
    boolean hasPrevious();
    Song previous();
    default void addToNext(Song song) {};
}
