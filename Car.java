public class Car {
private String make;
private String model;
private int year;
private int miles;
private String color;
private double cost;
//initaize

public Car(int year, String make, String model, int miles, String color, double cost){
    this.year = year;
    this.make = make;
    this.model = model;
    this.miles = miles;
    this.color = color;
    this.cost = cost;
}
//constructor

public Car(Car other) {
    this.make = other.make;
    this.model = other.model;
    this.year = other.year;
    this.miles = other.miles;
    this.color = other.color;
    this.cost = other.cost;
}
//copy constructor

public String getMake(){return make;}
public String getModel(){return model;}
public int getYear() {return year;}
public int getMiles(){return miles;}
public String getColor(){return color;}
public double getCost() {return cost;}
 //getters

public void setMake(String make){this.make = make;}
public void  setModel(String model){this.model = model;}
public void  setYear(int year) {this.year = year;}
public  void setMiles(int miles){this.miles = miles;}
public void setColor(String color){this.color = color;}
public void setCost(double cost) {this.cost = cost;}
//setters

public String toString() {
        return this.year + "\t" + this.make + "\t" + this.model + "\t" + this.miles + "\t" + this.color + "\t" + "$" + this.cost;
    }
//formats
public void driveOffLot()
{
    System.out.println("The " + this.year + " " + this.make + " " + this.model + " " + this.miles + " " + this.color + " $" + cost + "drives off lot.");
}
//print drive off message
}
