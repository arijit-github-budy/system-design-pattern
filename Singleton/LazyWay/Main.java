package Singleton.LazyWay;

import java.lang.reflect.Constructor;

public class Main {
    public static void main(String[] args) throws Exception {
        Singleton singletonOne = Singleton.getInstance();

        System.out.println(singletonOne.hashCode());
        
        Singleton singletonTwo = Singleton.getInstance();
        System.out.println(singletonTwo.hashCode());

        // Reflex API to break the singleton pattern
        Constructor<Singleton> constructor = Singleton.class.getDeclaredConstructor();
        constructor.setAccessible(true);
        Singleton singletonThree = constructor.newInstance();

        System.out.println(singletonThree.hashCode());
    }
}
