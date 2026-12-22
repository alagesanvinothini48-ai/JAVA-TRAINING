class Animal {
    void eat() {
        System.out.println("Animal eats food");
    }
     public static void main(String[] args) {

        BabyHorse h = new BabyHorse();

        h.eat();   
        h.run();  
        h.sound(); 
    }
}

class Horse extends Animal {
    void run() {
        System.out.println("Horse runs fast");
    }
}


class BabyHorse extends Horse {
    void sound () {
        System.out.println("Baby horse makes a sound");
    }
}