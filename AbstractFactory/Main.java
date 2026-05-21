package AbstractFactory;

public class Main {
    public static void main(String[] args) {
        Employee androidDev = EmployeeFactory.getEmployee(new AndroidDevFactory());
        System.out.println("Android Developer Name: " + androidDev.name());        
        System.out.println("Android Developer Salary: " + androidDev.salary());

        Employee webDev = EmployeeFactory.getEmployee(new WebDevFactory());
        System.out.println("Web Developer Name: " + webDev.name());
        System.out.println("Web Developer Salary: " + webDev.salary());

        Employee designer = EmployeeFactory.getEmployee(new DesignerDevFactory());
        System.out.println("Designer Name: " + designer.name());
        System.out.println("Designer Salary: " + designer.salary());
    }
}
