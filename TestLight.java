 class Light {
    String color;

    Light() {
        this("White");
        System.out.println("Light: Default constructor");
    }

    Light(String color) {
        this.color = color;
        System.out.println("Light: Color constructor with color = " + color);
    }
}

class LED extends Light {
    int power;

    LED() {
        this("Blue", 5);
        System.out.println("LED: Default constructor");
    }

    LED(String color, int power) {
        super(color); // Call parent Light(String)
        this.power = power;
        System.out.println("LED: Color+Power constructor, power = " + power);
    }
}

public class TestLight {
    public static void main(String[] args) {
        new LED();
        System.out.println("---");
        new LED("Red", 10);
    }
}
 
    

