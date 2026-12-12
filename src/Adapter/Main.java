package Adapter;

public class Main {
    public static void main(String[] args) {
        Adapter adapter = new Adapter(new LegacyPrinter());
        adapter.printNew();
    }
}
