package Iterator;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

interface Iterator<T>{
    boolean hasNext();
    T next();
}

interface Iterable<T> {
    Iterator<T> getIterator();
}

// Concrete Iterators
class LinkedListIterator implements Iterator<Integer> {
    private LinkedList current;

    public LinkedListIterator(LinkedList head){
        current = head;
    }

    public boolean hasNext(){
        return current != null;
    }

    public Integer next(){
        int value = current.data;
        current = current.next;
        return value;
    }
}

class BinaryTreeInorderIterator implements Iterator<Integer>{
    private Deque<BinaryTree> stk = new ArrayDeque<>();

    private void pushLefts(BinaryTree node){
        while (node != null){
            stk.push(node);
            node = node.left;
        }
    }

    public BinaryTreeInorderIterator(BinaryTree root){
        pushLefts(root);
    }

    public boolean hasNext(){
        return !stk.isEmpty();
    }

    public Integer next(){
        BinaryTree node = stk.pop();
        int value = node.data;
        if(node.right != null){
            pushLefts(node.right);
        }

        return value;
    }
}

class PlayListIterator implements Iterator<Song>{
    public List<Song> vec;
    private int index = 0;

    public PlayListIterator(List<Song> vec){
        this.vec = vec;
    }

    public boolean hasNext(){
        return index < vec.size();
    }

    public Song next(){
        return vec.get(index++);
    }
}




// Linked list
class LinkedList implements Iterable<Integer> {
    public int data;
    public LinkedList next;

    public LinkedList(int value){
        this.data = value;
        this.next = null;
    }
    
    public Iterator<Integer> getIterator(){
        return new LinkedListIterator(this);
    }
}

class BinaryTree implements Iterable<Integer> {
    public int data;
    public BinaryTree left;
    public BinaryTree right;

    public BinaryTree(int value){
        this.data = value;
        this.left = null;
        this.right = null;
    }

    public Iterator<Integer> getIterator(){
        return new BinaryTreeInorderIterator(this);
    }
}

class Song {
    public String title;
    public String artist;

    public Song (String title, String artist){
        this.title = title;
        this.artist = artist;
    }
}

class Playlist implements Iterable<Song>{
    public List<Song> songs = new ArrayList<>();

    public void addSong(Song song){
        songs.add(song);
    }

    public Iterator<Song> getIterator(){
        return new PlayListIterator(songs);
    }
}

public class Main {
    public static void main(String[] args) {
        //------------------------------------------------
        // LinkedList: 1 → 2 → 3
        LinkedList list = new LinkedList(1);
        list.next = new LinkedList(2);
        list.next.next = new LinkedList(3);
        
        Iterator<Integer> iterator1 = list.getIterator();

        System.out.print("LinkedList contents: ");
        while(iterator1.hasNext()){
            System.out.print(iterator1.next() + " ");
        }
        System.out.println();
        
        //------------------------------------------------
        // BinaryTree:
        //    2
        //   / \
        //  1   3

        BinaryTree root = new BinaryTree(1);
        root.left = new BinaryTree(2);
        root.right = new BinaryTree(3);

        Iterator<Integer> iterator2 =  root.getIterator();

        
        System.out.print("BinaryTree inorder: ");
        while (iterator2.hasNext()) {
            System.out.print(iterator2.next() + " ");
        }
        System.out.println();

        //------------------------------------------------
        // Playlist
        Playlist playlist = new Playlist();
        playlist.addSong(new Song("Admirin You", "Karan Aujla"));
        playlist.addSong(new Song("Husn", "Anuv Jain"));

        Iterator<Song> iterator3 =  playlist.getIterator();

        System.out.println("Playlist songs:");
        while (iterator3.hasNext()) {
            Song s = iterator3.next();
            System.out.println("  " + s.title + " by " + s.artist);
        }
    }
}
