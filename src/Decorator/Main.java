package Decorator;

public class Main {
    public static void main(String[] args){
//        Coffee coffee = new SugarDecorator(new MilkDecorator(new Espresso()));
        Coffee coffee = new MilkDecorator(new SugarDecorator(new MilkDecorator(new Espresso())));

        System.out.println("Описание: " + coffee.getDescription());
        System.out.println("Цена: " + coffee.getCost());

    }
}
