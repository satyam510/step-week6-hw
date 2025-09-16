abstract class Food {
    public final void prepare() {
        wash();
        cook();
        serve();
    }
    abstract void wash();
    abstract void cook();
    abstract void serve();
}

class Pizza extends Food {
    void wash() { System.out.println("Washing veggies"); }
    void cook() { System.out.println("Baking pizza"); }
    void serve() { System.out.println("Serving pizza"); }
}

class Soup extends Food {
    void wash() { System.out.println("Washing ingredients"); }
    void cook() { System.out.println("Boiling soup"); }
    void serve() { System.out.println("Serving soup"); }
}

public class TestFood {
    public static void main(String[] args) {
        new Pizza().prepare();
        System.out.println("---");
        new Soup().prepare();
    }
}
