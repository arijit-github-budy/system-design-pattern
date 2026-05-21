package Iterator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;

interface Post {
    String getContent();
}

interface PostIterator {
    boolean hasNext();
    Post next();
}

interface FeedProvider{
    PostIterator getPostIterator();
}

// Simple Implementation of a Post
class SocialPost implements Post{
    private String text;
    public SocialPost(String text){
        this.text = text;
    }

    public String getContent(){
        return text;
    }
}

// --- 2. CONCRETE PROVIDERS (Different Data Structures) ---

// A. ArrayList Implementation (Sequential Access)
class TrendingPosts implements FeedProvider{
    private List<Post> posts = new ArrayList<>();

    public void addPost(String msg){
        posts.add(new SocialPost("[TRENDING] " + msg));
    }

    @Override
    public PostIterator getPostIterator(){
        return new PostIterator() {
            private int index = 0;
            
            public boolean hasNext(){
                return index < posts.size();
            }

            public Post next(){
                return posts.get(index++);
            }
        };
    }
}

// B. Queue Implementation (FIFO - First In First Out)
class NotificationQueue implements FeedProvider {
    private Queue<Post> notifications = new LinkedList<>();

    public void addPost(String msg){
        notifications.add(new SocialPost("[NOTIF] " + msg));
    }

    @Override
    public PostIterator getPostIterator(){
        return new PostIterator() {
            public boolean hasNext(){
                return !notifications.isEmpty();
            }

            public Post next(){
                return notifications.poll();
            }
        };
    }
}

// C. Manual Linked List (Pointer Based Traversal)
class LegacyFeed implements FeedProvider {
    private LinkedList<Post> legacyPosts = new LinkedList<>();

    public void addPost(String msg){
        legacyPosts.add(new SocialPost("[LEGACY] " + msg));
    }

    @Override
    public PostIterator getPostIterator(){
        return new PostIterator() {
            private int current = 0;
            
            public boolean hasNext(){
                return current < legacyPosts.size();
            }

            public Post next(){
                return legacyPosts.get(current++);
            }
        };
    }
}

class PriorityAds implements FeedProvider {
    class Node{
        Post ad;
        Node left, right;
        Node(Post ad){
            this.ad = ad;
        }
    }

    private Node root;

    public void add(String msg) { root = insert(root, new SocialPost("[AD] " + msg)); }
    private Node insert(Node node, Post ad){
        if(node == null) return new Node(ad);

        node.right = insert(node.right, ad);
        return node;
    }

    @Override
    public PostIterator getPostIterator(){
        return new PostIterator(){
            private Stack<Node> stack = new Stack<>();
            { pushLeft(root); }
            private void pushLeft(Node node) {
                while (node != null) { stack.push(node); node = node.left; }
            }
            public boolean hasNext() { return !stack.isEmpty(); }
            public Post next() {
                Node node = stack.pop();
                pushLeft(node.right);
                return node.ad;
            }
        };
    }

}

public class FeedSystem {
    public static void main(String[] args) {
        TrendingPosts trending = new TrendingPosts();
        trending.addPost("Design Patterns are booming!");
        trending.addPost("Java is still King.");

        NotificationQueue notifications = new NotificationQueue();
        notifications.addPost("Rahul liked your post.");

        LegacyFeed legacy = new LegacyFeed();
        legacy.addPost("Post from 2010: Hello World.");

        PriorityAds ads = new PriorityAds();
        ads.add("Buy Kursi - 50% Off!");
        ads.add("Special Offer on Laptops.");

        // Storing all in a unified list (Liskov Substitution Principle)
        List<FeedProvider> sources = Arrays.asList(trending, notifications, legacy, ads);

        System.out.println("========================================");
        System.out.println("   GENERATING YOUR UNIFIED SOCIAL FEED  ");
        System.out.println("========================================\n");

        for (FeedProvider source : sources) {
            PostIterator it = source.getPostIterator();
            while (it.hasNext()) {
                // Client only talks to the Iterator interface
                System.out.println(">> " + it.next().getContent());
            }
        }
        
        System.out.println("\n========================================");
        System.out.println("Feed Processed Successfully.");
    }
}
