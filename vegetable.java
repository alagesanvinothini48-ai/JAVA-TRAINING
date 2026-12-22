 public class vegetable {
    void healthy() {
        System.out.println("vegetable are healthy");
    }
     public static void main(String[] args) {

        carrot c = new carrot();

        c.healthy(); 
        c.orange();  

        beetroot b = new beetroot();
        b.healthy();
        b.pink();
    }
}

class carrot extends vegetable {
    void orange() {
        System.out.println("carrot is orange in colour");
    }
}


class beetroot extends vegetable {
    void pink () {
        System.out.println("beetroot is pink in colour");
    }
}

    

