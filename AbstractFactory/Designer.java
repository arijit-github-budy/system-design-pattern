package AbstractFactory;

public class Designer implements Employee  {
    @Override
    public int salary() {
        return 70000;
    }

    @Override
    public String name() {
        return "Designer";
    }
}
