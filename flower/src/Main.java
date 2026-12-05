public class Main {
    public static void main(String[] args) throws InterruptedException {
        Effect effect = new Effect();
        effect.type("Oi! Tenho uma surpresa para você ");

        Thread.sleep(1000);

        Flower flower = new Flower();
        flower.print();

        effect.type("Uma flor para o melhor chamber das ranqueadas");
    }
}