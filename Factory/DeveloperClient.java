package Factory;

public class DeveloperClient {
    public static void main(String[] args) {

        EmployeeFactory.registerEmployee("android", new AndroidDeveloper());
        EmployeeFactory.registerEmployee("web", new WebDeveloper());

        Employee android = EmployeeFactory.getEmployee("ANDROID");
        System.out.println("Android Developer Salary: " + android.getSalary());
        Employee web = EmployeeFactory.getEmployee("WEB");
        System.out.println("Web Developer Salary: " + web.getSalary());
    }
}
