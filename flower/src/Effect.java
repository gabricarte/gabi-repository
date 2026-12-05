public class Effect {
    String ROSA  = "\u001B[95m";

    public void type(String texto) throws InterruptedException {
        for (char c : texto.toCharArray()) {
            System.out.print(ROSA + c);
            Thread.sleep(80);
        }
        System.out.println();
    }
}
