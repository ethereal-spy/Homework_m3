package Chain_of_responsibility;

public abstract class SupportHandler {
    SupportHandler nextHandler;

    public SupportHandler setNext(SupportHandler nextHandler) {
        this.nextHandler = nextHandler;
        return nextHandler;
    }

    abstract void handle(String problem);
}
