package Music.startegies;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

import Music.models.Playlist;
import Music.models.Song;

public class CustomQueueStrategy implements PlayStrategy {
    private Playlist currentPlaylist;
    private int currentIndex;
    private Queue<Song> newqQueue;
    private Stack<Song> prevStack;

    public CustomQueueStrategy() {
        currentPlaylist = null;
        currentIndex = -1;
        newqQueue = new LinkedList<>();
        prevStack = new Stack<>();
    }

    private Song nextSequential() {
        if (currentPlaylist.getSize() == 0) {
            throw new RuntimeException("Playlist is empty.");
        }
        currentIndex = currentIndex + 1;
        return currentPlaylist.getSongs().get(currentIndex);
    }

    private Song previousSequential() {
        if (currentPlaylist.getSize() == 0) {
            throw new RuntimeException("Playlist is empty.");
        }
        currentIndex = currentIndex - 1;
        return currentPlaylist.getSongs().get(currentIndex);
    }

    @Override
    public void setPlaylist(Playlist playlist) {
        currentPlaylist = playlist;
        currentIndex = -1;
        newqQueue.clear();
        prevStack.clear();
    }

    @Override
    public boolean hasNext() {
        return currentPlaylist != null && currentIndex + 1 < currentPlaylist.getSize();
    }

    @Override
    public boolean hasPrevious() {
        return (currentIndex - 1 > 0);
    }

    @Override
    public Song next() {
        if (currentPlaylist == null || currentPlaylist.getSize() == 0) {
            throw new RuntimeException("No playlist loaded or playlist is empty.");
        }

        if (!newqQueue.isEmpty()) {
            Song s = newqQueue.poll();

            for (int i = 0; i < currentPlaylist.getSongs().size(); ++i) {
                if (currentPlaylist.getSongs().get(i) == s) {
                    currentIndex = i;
                    break;
                }
            }

            return s;
        }

        // Otherwise sequential
        return nextSequential();
    }

    @Override
    public Song previous() {
        if (currentPlaylist == null || currentPlaylist.getSize() == 0) {
            throw new RuntimeException("No playlist loaded or playlist is empty.");
        }

        if (!prevStack.isEmpty()) {
            Song s = prevStack.pop();

            for (int i = 0; i < currentPlaylist.getSongs().size(); ++i) {
                if (currentPlaylist.getSongs().get(i) == s) {
                    currentIndex = i;
                    break;
                }
            }

            return s;
        }

        // Otherwise sequential
        return previousSequential();
    }
}
