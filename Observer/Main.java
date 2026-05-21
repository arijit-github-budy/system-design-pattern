package Observer;

import java.util.ArrayList;
import java.util.List;

// Subscriber
interface ISubscriber {
    void update();
}

// Observable interface: a YouTube channel interface
interface IChannel {
    void subscribe(ISubscriber subscriber);

    void unsubscribe(ISubscriber subscriber);

    void notifySubscribers();
}

// Concrete Subject: a YouTube channel that observers can subscribe to
class Channel implements IChannel {
    private List<ISubscriber> subscribers;
    private String name;
    private String latestVideo;

    public Channel(String name) {
        this.name = name;
        this.subscribers = new ArrayList<>();
    }

    @Override
    public void subscribe(ISubscriber subscriber) {
        if (this.subscribers.contains(subscriber))
            return;

        this.subscribers.add(subscriber);
    }

    @Override
    public void unsubscribe(ISubscriber subscriber) {
        if (!this.subscribers.contains(subscriber))
            return;

        this.subscribers.remove(subscriber);
    }

    @Override
    public void notifySubscribers() {
        for (ISubscriber subscriber : subscribers) {
            subscriber.update();
        }
    }

    public void uploadVideo(String title) {
        this.latestVideo = title;
        System.out.println("\n[" + name + " uploaded \"" + title + "\"]");
        this.notifySubscribers();
    }

    public String getVideoData() {
        return "\nCheckout our new Video : " + latestVideo + "\n";
    }
}

class Subscriber implements ISubscriber {
    private String name;
    private Channel channel;

    public Subscriber(String name, Channel channel){
        this.name = name;
        this.channel = channel;    
    }

    @Override
    public void update() {
        System.out.println("Hey " + name + "," + channel.getVideoData());
    }
}

public class Main {
    public static void main(String[] args) {
        Channel channel = new Channel("ArijitWorld");

        Subscriber subscriber1 = new Subscriber("Akhil", channel);
        Subscriber subscriber2 = new Subscriber("Aman", channel);

        channel.subscribe(subscriber1);   
        channel.subscribe(subscriber2);

        channel.uploadVideo("My first video");

        channel.unsubscribe(subscriber1);

        channel.uploadVideo("My second video");
    }
}
