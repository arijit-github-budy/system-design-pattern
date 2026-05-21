package AbstractFactory;

public class DesignerDevFactory extends EmployeeAbstractFactory {
    @Override
    public Employee createEmployee() {
        return new Designer();
    }
}
