public class Dealership {
    private Car[] inventory;
    
     public Dealership(int size) {
        inventory = new Car[size];
     }


    public void setCar(int index, Car car){
        if (index < 0 || index >= inventory.length){
          System.out.println("Error: index" + index + " out of range");
          return;
        }
      inventory[index] = new Car(car);
    }

    public Car getCar(int index){
      if (index < 0 || index >= inventory.length){
          System.out.println("Error: index" + index + " out of range");
          return null;
      }
      if (inventory[index] == null ){
        System.out.println("That slot is empty.");
        return null;
      }
     return new Car(inventory[index]);
}

public void printInventory(){
    System.out.println("======Dealership Inventory======");
    for (int i=0; i < inventory.length; i++){
        if (inventory[i] != null){
            System.out.println("[" + i + "]" + inventory[i].toString());
        }
    }
}

public void searchByBudget(double budget){
    System.out.println("Cars under $" + budget + ":");
    boolean found = false;
    for (int i = 0; i < inventory.length; i++){
        if (inventory[i] != null && inventory[i].getCost() <= budget){
            System.out.println("[" + i + "]" + inventory[i].toString());
            found = true;
        }
    }
    if (!found){
        System.out.println("No cars found within budget.");
    }
}

public void sellCar(int index){
    if (index < 0 || index >= inventory.length){
          System.out.println("Error: index" + index + " out of range");
        return;
      }
    if (inventory[index] == null ){
        System.out.println("That slot is empty.");
        return;
      }
    System.out.println("You purchased: " + inventory[index].toString());
    inventory[index].driveOffLot();
    inventory[index] = null;
    }
}


