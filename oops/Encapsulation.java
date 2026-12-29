class bike{
    private String name;
    private int speed;
    private int mileage;
    private int distance;
// Encapsulation can be implemented using the following techniques:

// Declare instance variables as private to restrict direct access from outside the class.
// Provide getter and setter methods when external access or modification is required.
// Add validation inside methods to ensure that only acceptable values are assigned.
    
    void setName(String name){
        this.name = name;
    }
    
    String getName(){
        return name;
    }
    int getSpeed(){
        return speed;
    }

    void setSpeed(int speed){
        this.speed = speed;
    }
    int getMileage(){
        return mileage;
    }
    void setMileage(int mileage){
        this.mileage = mileage;
    }
    int getDistance(){
        return distance;
    }

    void setDistance(int distance){
        this.distance = distance;
    }


    int MoneySpent(){
        return distance/mileage;
    }



}

public class Encapsulation {
 
    public static void main(String [] args){
        bike b = new bike();
        b.setName("Honda");
        b.setSpeed(100);
        b.setMileage(20);
        b.setDistance(200);

        System.out.println("Bike name: " + b.getName());
        System.out.println("Bike speed: " + b.getSpeed());
        System.out.println("Bike mileage: " + b.getMileage());
        System.out.println("Bike distance: " + b.getDistance());
        System.out.println("Money spent: " + b.MoneySpent());
    }
}
