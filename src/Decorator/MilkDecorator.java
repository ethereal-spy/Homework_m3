package Decorator;

public class MilkDecorator extends CoffeeDecorator {

    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public double getCost() {
        return super.getCost() + 150;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", молоко";
    }
}
