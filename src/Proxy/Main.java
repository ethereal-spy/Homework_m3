package Proxy;

public class Main {
    public static void main(String[] args) {
//        Database proxy = new ProxyDataBase("неверный_пароль");
//        proxy.getData();

        Database proxy = new ProxyDataBase("верный_пароль");
        proxy.getData();
    }
}
