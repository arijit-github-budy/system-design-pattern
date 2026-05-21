package Singleton.EagerWay;

public class Main {
    public static void main(String[] args) {
        Singleton singletonOne = Singleton.getInstance();

        System.out.println(singletonOne.hashCode() + " - Singleton One");
        
        Singleton singletonTwo = Singleton.getInstance();
        System.out.println(singletonTwo.hashCode() + " - Singleton Two");
    }
}
