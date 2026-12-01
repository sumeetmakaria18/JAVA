public class abstractclass{
    public static void main(String[] args) {
        Car c = new FuelCar();
        c.start();
        c.accerelate();
        c.brake();
        
    }
}
 abstract class Car{
    void start(){
        System.out.println("Car is Started");
    }
    abstract void accerelate();
    
    abstract void brake();
}
class FuelCar extends Car{

    @Override
    void accerelate(){
        System.out.println("Fuel Car is Accerelate at 10km/hrs");
    }

    @Override
    void brake(){
        System.out.println("Fuel Car is stopping");
    }
}
class ElectricCar extends Car{

     @Override
    void accerelate(){
        System.out.println("Electirc Car is Accerelate at 10km/hrs");
    }

     @Override
    void brake(){
        System.out.println("Electirc Car is stopping");
    }
}