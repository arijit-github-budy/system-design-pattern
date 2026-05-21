package AbstractFactory;

public class WebDeveloper implements Employee  {
    @Override
    public int salary() {
        return 80000;
    }

    @Override
    public String name() {
        return "Web Developer";
    }
}
