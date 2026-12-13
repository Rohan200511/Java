package OOPS;

class Engine{
    private int horsePower;

    Engine(int horsePower){
        this.horsePower = horsePower;
    }

    void start(){
        System.out.println("Engine Starting..");
    }

    void stop(){
        System.out.println("Engine Stop..");
    }

    protected int getHorsepower(){
        return horsePower;
    }
}

class Car{
    private String brand;
    private String model;
    private Engine engine;

    Car(String brand , String model , int horsePower){
        this.brand = brand;
        this.model = model;
        this.engine = new Engine(horsePower);
    }

    void startCar(){
        engine.start();
    }

    void stopCar(){
        engine.stop();
    }

    void displayDetails(){
        System.out.println("Brand: " + this.brand + " " + "Model: " + model + " " + "HorsePower: " + engine.getHorsepower());
    }

}

public class CompoInheri {
    public static void main(String[] args) {
        Car c1 = new Car("BMW", "M4", 503);
        Car c2 = new Car("Toyota", "Fortuner", 201);

        c1.startCar();
        c1.displayDetails();
        c1.stopCar();

        c2.startCar();
        c2.displayDetails();
        c2.stopCar();
    }
}
