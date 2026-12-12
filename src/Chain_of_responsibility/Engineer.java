package Chain_of_responsibility;

public class Engineer extends SupportHandler {
    @Override
    void handle(String problem) {
        if (problem.contains("2")) {
            System.out.println("Я инженер, я помогу");
        } else if (nextHandler != null) {
            System.out.println("С этой проблемой не к инженеру, направляю к директору");
            nextHandler.handle(problem);
        }
    }
}
