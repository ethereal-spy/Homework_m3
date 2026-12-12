package Decorator;

public class Espresso implements Coffee{

    @Override
    public double getCost() {
        return 300;
    }

    @Override
    public String getDescription() {
        return "эспрессо";
    }
}
