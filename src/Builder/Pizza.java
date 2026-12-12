package Builder;

public class Pizza {

    public String cheese;
    public String sauce;
    public boolean chicken;
    public boolean pineapple;

    public static class Builder {

        public String cheese;
        public String sauce;
        public boolean chicken;
        public boolean pineapple;

        Builder addCheese(String cheese) {
            this.cheese = cheese;
            return this;
        }

        Builder addSauce(String sauce) {
            this.sauce = sauce;
            return this;
        }

        Builder addChicken(boolean chicken) {
            this.chicken = chicken;
            return this;
        }

        Builder addPineapple(boolean pineapple) {
            this.pineapple = pineapple;
            return this;
        }

        Pizza build() {
            Pizza pizza = new Pizza();
            pizza.cheese = this.cheese;
            pizza.sauce = this.sauce;
            pizza.chicken = this.chicken;
            pizza.pineapple = this.pineapple;
            return pizza;
        }
    }

    @Override
    public String toString() {
        return "Моя пицца: " +
                "сыр - " + cheese +
                ", соус - " + sauce +
                ", курица - " + (chicken ? "надо" : "не надо") +
                ", ананасы - " + (pineapple ? "надо" : "не надо");
    }
}
