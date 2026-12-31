public class Lecture3Demo {
    public static void main(String[] args) {
        Student student = new Student("Aida");
        student.eat();
        student.learn();

        Driver driver = new Driver("Aida");
        Car firstCar = new Car(driver);
        Car secondCar = new Car(driver);

        firstCar.start();
        firstCar.showDriver();
        secondCar.showDriver();
    }

    static class Person {
        protected String name;
        Person(String name) { this.name = name; }
        void eat() { System.out.println(name + " eats"); }
    }

    static class Student extends Person {
        Student(String name) { super(name); }
        @Override void eat() { System.out.println("Student eats differently"); }
        void learn() { System.out.println("Student learns"); }
    }

    static class Engine {
        void start() { System.out.println("Engine started"); }
    }

    static class Driver {
        private final String name;
        Driver(String name) { this.name = name; }
    }

    static class Car {
        private final Engine engine = new Engine();
        private final Driver driver;
        Car(Driver driver) { this.driver = driver; }
        void start() { engine.start(); }
        void showDriver() { System.out.println("Driver: " + driver.name); }
    }
}
