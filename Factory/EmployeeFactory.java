package Factory;

import java.util.HashMap;
import java.util.Map;

public class EmployeeFactory {
    
    // ## OCP principle is violated here, if we want to add new type of employee, we need to change the code of this class. To avoid this, we can use reflection to create object of the class. We can use
    // public static Employee getEmployee(String type) {
    //     if(type.trim().equalsIgnoreCase("ANDROID")){
    //         return new AndroidDeveloper();
    //     }else if(type.trim().equalsIgnoreCase("WEB")){
    //         return new WebDeveloper();
    //     }
    //     return null;
    // }

    private static Map<String, Employee> internalMap = new HashMap<>();

    public static void registerEmployee(String type, Employee employee) {
        // This method can be used to register new type of employee without changing the code of this class.
        // We can use a map to store the type and the employee object.
        internalMap.put(type.trim().toUpperCase(), employee);
    }

    public static Employee getEmployee(String type){
        // This method can be used to get the employee object based on the type.
        // We can use the map to get the employee object based on the type.
        return internalMap.get(type.trim().toUpperCase());
    }
}
