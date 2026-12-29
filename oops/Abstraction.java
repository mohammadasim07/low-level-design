abstract class Car{
    abstract void start();

    void stop(){
        System.out.println("car stop");
    }
}


class Audi extends Car{
    void start(){
        System.out.println("car start");
    }
}


public class Abstraction{

    public static void main(String [] args){
        Car car = new Audi();
        car.start();
        car.stop();
    }  
}
