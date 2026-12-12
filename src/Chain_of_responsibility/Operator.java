package Chain_of_responsibility;

public class Operator extends SupportHandler {
    @Override
    void handle(String problem) {
        if (problem.contains("1")){
            System.out.println("Я оператор, я помогу");
        } else if (nextHandler != null) {
            System.out.println("С этой проблемой не к оператору, направляю к инженеру");
            nextHandler.handle(problem);
        }
    }
}
