package Chain_of_responsibility;

public class Director extends SupportHandler {
    @Override
    void handle(String problem) {
        if (problem.contains("3")) {
            System.out.println("Я директор, я помогу");
        } else if (nextHandler != null){
            System.out.println("С этой проблемой не к директору, направляю к следующему специалисту");
            nextHandler.handle(problem);
        }
        else {
            System.out.println("С этой проблемой не к директору и вообще не в нашу компанию - мы решаем только 3 проблемы!");
        }
    }
}

