package Builder;

public class Main {
    public static void main(String[] args) {
        Pizza.Builder builder = new Pizza.Builder();

        System.out.println(builder
                .addCheese("три сыра")
                .addSauce("сливочный")
                .addChicken(true)
                .addPineapple(false)
                .build()
        );
    }
}
