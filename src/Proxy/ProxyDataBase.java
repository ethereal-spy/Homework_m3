package Proxy;

public class ProxyDataBase implements Database {
    Database database = new RealDataBase();
    String yourPassword;
    private final String password = "верный_пароль";

    public ProxyDataBase(String yourPassword) {
        this.yourPassword = yourPassword;
    }

    @Override
    public void getData() {
        System.out.println("Проверяю пароль...");
        if (yourPassword.equals(password)) {
            System.out.println("Получаю данные");
            database.getData();
        } else {
            System.out.println("Доступ запрещен");
        }
    }
}
