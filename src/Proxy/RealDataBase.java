package Proxy;

public class RealDataBase implements Database {
    @Override
    public void getData() {
        System.out.println("Данные получены");
    }
}
