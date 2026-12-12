package Chain_of_responsibility;

public class Main{
    public static void main(String[] args){
        SupportHandler operator = new Operator();
        SupportHandler engineer = new Engineer();
        SupportHandler director = new Director();

        operator.setNext(engineer).setNext(director);

//        operator.handle("проблема №1");
//        operator.handle("проблема №2");
//        operator.handle("проблема №3");
        operator.handle("проблема №4");
    }
}

