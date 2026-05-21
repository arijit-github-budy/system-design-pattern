package Factory;

public class AndroidDeveloper implements Employee {
    @Override
    public int getSalary(){
        System.out.println("Android Developer Salary");
        return 150000;
    }
}
