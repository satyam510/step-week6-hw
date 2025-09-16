class Weather {
    Weather() { System.out.println("Weather created"); }
    void display() { System.out.println("General weather"); }
}

class Storm extends Weather {
    Storm() { 
        super();
        System.out.println("Storm created"); 
    }
    @Override
    void display() { System.out.println("Stormy weather"); }
}

class Thunderstorm extends Storm {
    Thunderstorm() {
        super();
        System.out.println("Thunderstorm created");
    }
    @Override
    void display() { System.out.println("Thunder and lightning!"); }
}

class Sunshine extends Weather {
    Sunshine() {
        super();
        System.out.println("Sunshine created");
    }
    @Override
    void display() { System.out.println("Bright sunny day"); }
}

public class TestWeather {
    public static void main(String[] args) {
        Weather[] arr = { new Thunderstorm(), new Sunshine() };
        for (Weather w : arr) {
            w.display();
        }
    }
}
