public class fruit {
    String name = "grapes";

    public static void main(String[] args) {
        juice j = new juice();
        j.display();
    }
}

class juice extends fruit {
    String name = "Watermelon juice";

    void display() {
        System.out.println(name);
        System.out.println(super.name);
    }
}

