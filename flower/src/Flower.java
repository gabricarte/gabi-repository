public class Flower {
    StringBuilder background = new StringBuilder();

    public void print() {
        addFlowerTop();

        addFlowerBody();

        addGround();

        System.out.println(background);
    }

    private void addFlowerTop() {
        addSpace(3);
        addPetals(2);
        nextLine();
        addSpace(2);
        addPetals(0);
        addSpace(0);
        addCenter(0);
        addSpace(1);
        addPetals(0);
        nextLine();
        addSpace(3);
        addPetals(2);
    }

    private void addFlowerBody() {
        for (int i = 0; i <= 2; i++) {
            nextLine();
            addSpace(5);
            addVerticalLine();
        }
    }

    private void aux(int quantity, String text) {
        for (int i = 0; i <= quantity; i++) {
            background.append(text);
        }
    }

    private void addSpace(int space) {
        aux(space, " ");
    }

    private void addPetals(int petals) {
        aux(petals, "0 ");
    }

    private void nextLine() {
        background.append("\n");
    }

    private void addCenter(int center) {
        aux(center, "*");
    }

    private void addVerticalLine() {
        background.append("|");
    }

    private void addGround() {
        nextLine();
        aux(13, "~");
    }
}
