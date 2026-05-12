/*
 * Has-A Relation in Java:
 * One class uses another class object.
 *
 * Strong Relationship = Composition
 * Weak Relationship = Aggregation
 *
 * In this example:
 * - Strong relationship: Car has Engine created inside it (eager instantiation)
 * - Weak relationship: Car has Engine passed from outside (lazy instantiation)
 */

// Engine class
class Engine {
    void start() {
        System.out.println("Engine started");
    }
}

// Strong relationship (Composition / Eager Instantiation)
class StrongCar {
    // Engine object created inside the class
    private Engine engine = new Engine();

    void drive() {
        engine.start();
        System.out.println("Strong Car is moving");
    }
}

// Weak relationship (Aggregation / Lazy Instantiation)
class WeakCar {
    // Engine object will be given from outside
    private Engine engine;

    // Lazy instantiation: object is passed when needed
    WeakCar(Engine engine) {
        this.engine = engine;
    }

    void drive() {
        engine.start();
        System.out.println("Weak Car is moving");
    }
}

public class HasARelation{
    public static void main(String[] args) {

        // Strong relationship example
        StrongCar strongCar = new StrongCar();
        strongCar.drive();

        System.out.println();

        // Weak relationship example
        Engine engine = new Engine();
        WeakCar weakCar = new WeakCar(engine);
        weakCar.drive();
    }
}