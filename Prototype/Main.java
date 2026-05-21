package Prototype;

public class Main {
    public static void main(String[] args) {

        // Create an instance of NetworkConnection and load important data
        NetworkConnection networkConnection = new NetworkConnection();
        networkConnection.setIp("192.168.1.1");
        networkConnection.setPort(8080);
        networkConnection.loadVeryImportantData();

        // Clone the original NetworkConnection instance to create a new instance
        NetworkConnection clonedConnectionOne = (NetworkConnection) networkConnection.clone();
        clonedConnectionOne.setIp("192.168.1.2");
        clonedConnectionOne.setPort(8081);
        
        // Clone the original NetworkConnection instance again to create another new instance
        NetworkConnection clonedConnectionTwo = (NetworkConnection) networkConnection.clone();
        clonedConnectionTwo.setIp("192.168.1.3");
        clonedConnectionTwo.setPort(8082);
        
        networkConnection.getDataLists().remove(0); // Modify the original instance's data list to demonstrate that the cloned instance is unaffected
        
        System.out.println("Original Network Connection: " + networkConnection);
        System.out.println("Cloned Network Connection One: " + clonedConnectionOne);
        System.out.println("Cloned Network Connection Two: " + clonedConnectionTwo);
    }
}
