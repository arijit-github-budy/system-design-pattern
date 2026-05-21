package Singleton.EagerWay;

public class Singleton {
    // Eager initialization: instance is created at the time of class loading
    private static Singleton instance = new Singleton();

    // Private constructor to prevent instantiation from other classes
    private Singleton(){ }

    public static Singleton getInstance() {
        return instance;
    }
}
