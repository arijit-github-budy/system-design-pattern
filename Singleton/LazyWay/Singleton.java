package Singleton.LazyWay;

// 1. Reflex API can be used to break the singleton pattern by creating multiple instances of the class, even if the constructor is private. To prevent this, we can throw an exception in the constructor if an instance already exists.
// 2. Deserialization can also break the singleton pattern by creating a new instance of the class during the deserialization process. To prevent this, we can implement the readResolve() method to return the existing instance instead of creating a new one.
// 3. Cloneable interface can also break the singleton pattern by allowing the creation of a new instance through cloning. To prevent this, we can override the clone() method to throw an exception or return the existing instance.
// 4. Use Enum to implement singleton pattern, as it provides built-in protection against reflection and serialization attacks, ensuring that only one instance of the class can be created.

public class Singleton {
    // Private member variable to hold the single instance of the class
    private static Singleton instance;

    // Private constructor to prevent instantiation
    private Singleton() {
        if(instance != null) {
            throw new RuntimeException("Breaking singleton pattern: instance already exists!");
        }
    }

    public static Singleton getInstance() {

        // Synchronized block to ensure thread safety when creating the instance
        // t1 and t2 both check if instance is null, and both enter the synchronized block.
        // t1 creates the instance and returns it, while t2 waits. After t1 releases the lock, t2 enters the synchronized block, checks if instance is null (which is now false), and simply returns the existing instance.
        synchronized(Singleton.class) {
            if(instance == null){
                instance = new Singleton();
                return instance;
            }
        }
        return instance;
    }

}
