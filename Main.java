import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Dealership dealer = new Dealership(50);

dealer.setCar(0, new Car(2022, "Nissan", "Altima", 32536, "Black", 28468.88));
dealer.setCar(1, new Car(2013, "Ford", "Explorer", 136581,	"Gray",	5073.52));
dealer.setCar(2, new Car(2013, "Hyundai", "Sonata",	39733,	"Gray",	12821.36));
dealer.setCar(3, new Car(2015, "BMW", "X3", 87274, "Blue", 11272.6));
dealer.setCar(4, new Car(2008, "Jeep",	"Wrangler",	142384,	"Orange", 2400));
dealer.setCar(5, new Car(2020, "Hyundai", "Sonata",	138869,	"Gray",	9169.65));
dealer.setCar(6, new Car(2005, "Toyota", "RAV4", 111155, "Gray", 3553.8));
dealer.setCar(7, new Car(2025, "Chevrolet",	"Malibu",	162582,	"Black", 12000));
dealer.setCar(8, new Car(2020, "Honda",	"Fit",	192805,	"Red",	9000));
dealer.setCar(9, new Car(2023,	"Subaru",	"Impreza",	141339,	"Yellow", 10800));
dealer.setCar(10, new Car(2005,	"Chevrolet",	"Tahoe",	182406,	"Brown",	2400));
dealer.setCar(11, new Car(2017,	"Toyota",	"Camry",	164532,	"Gray",	7200));
dealer.setCar(12, new Car(2018,	"Chevrolet",	"Tahoe",	101305,	"White",	12830.35));
dealer.setCar(13, new Car(2023,	"Chevrolet",	"Malibu",	52834,	"Yellow",	26489.88));
dealer.setCar(14, new Car(2021,	"Jeep",	"Compass",	122255,	"Yellow",	12439.2));
dealer.setCar(15, new Car(2024,	"Chevrolet",	"Equinox",	38893,	"Black",	30610.33));
dealer.setCar(16, new Car(2009,	"Jeep",	"Wrangler",	29859,	"White",	6805.64));
dealer.setCar(17, new Car(2006,	"Honda",	"Fit",	92016,	"Yellow",	4319.36));
dealer.setCar(18, new Car(2015,	"BMW",	"X5",	96314,	"Black",	10368.6));
dealer.setCar(19, new Car(2012,	"Hyundai",	"Santa Fe",	88912,	"Yellow",	7776.16));
dealer.setCar(20, new Car(2011,	"Ford",	"Escape",	177344,	"Green",	3600));
dealer.setCar(21, new Car(2013,	"Chevrolet",	"Equinox",	94683,	"Brown",	8425.36));
dealer.setCar(22, new Car(2008,	"Honda",	"CR-V",	154211,	"Brown",	2400));
dealer.setCar(23, new Car(2022,	"BMW",	"X3",	76899,	"Yellow",	20927.17));
dealer.setCar(24, new Car(2015,	"Chevrolet",	"Equinox",	105573,	"Gray",	9442.7));
dealer.setCar(25, new Car(2023,	"Chevrolet",	"Silverado",	82236,	"Orange",	21197.52));
dealer.setCar(26, new Car(2025,	"Nissan",	"Pathfinder",	48215,	"Gray",	30357));
dealer.setCar(27, new Car(2017,	"Honda",	"CR-V",	124639,	"Black",	9043.32));
dealer.setCar(28, new Car(2021,	"Subaru",	"Forester",	69680,	"Red",	20851.2));
dealer.setCar(29, new Car(2011,	"Jeep",	"Grand Cherokee",	75881,	"Gray",	7447.14));
dealer.setCar(30, new Car(2012,	"Chevrolet",	"Equinox",	103553,	"Blue",	6751.29));
dealer.setCar(31, new Car(2009,	"Ford",	"Escape",	198120,	"Yellow",	2400));
dealer.setCar(32, new Car(2006,	"Mercedes-Benz",	"GLE",	14023,	"Blue",	7439.08));
dealer.setCar(33, new Car(2024,	"Nissan",	"Sentra",	45339,	"Green",	29385.59));
dealer.setCar(34, new Car(2013,	"Ford",	"Explorer",	102199,	"Blue",	7824.08));
dealer.setCar(35, new Car(2022,	"Nissan",	"Pathfinder",	57502,	"Silver",	24224.66));
dealer.setCar(36, new Car(2012, "Ford", "Explorer", 65578, "Silver", 9409.54));
dealer.setCar(37, new Car(2006,	"Nissan",	"Frontier",	41285,	"Brown",	6348.6));
dealer.setCar(38, new Car(2013,	"Chevrolet",	"Tahoe",	46153,	"Black",	12307.76));
dealer.setCar(39, new Car(2009,	"Toyota",	"Prius",	177795,	"Green",	2400));
dealer.setCar(40, new Car(2022,	"Toyota",	"RAV4",	89777,	"Brown",	18737.91));
dealer.setCar(41, new Car(2021,	"Nissan",	"Frontier",	48426, "Yellow",	24251.84));
dealer.setCar(42, new Car(2017,	"Chevrolet",	"Equinox",	131351,	"Green",	8237.88));
dealer.setCar(43, new Car(2014,	"Mercedes-Benz",	"GLE",	100157,	"Yellow",	8985.87));
dealer.setCar(44, new Car(2009,	"Jeep",	"Compass",	35546,	"Yellow",	6578.16));
dealer.setCar(45, new Car(2016,	"Subaru",	"Crosstrek",	94302,	"Orange",	11626.78));
dealer.setCar(46, new Car(2012,	"Honda",	"Pilot",	102603,	"Gray",	6817.79));
dealer.setCar(47, new Car(2014,	"Mercedes-Benz",	"GLE",	123977,	"Yellow",	6842.07));
dealer.setCar(48, new Car(2025,	"Subaru",	"Outback",	59561,	"Black",	28087.8));
dealer.setCar(49, new Car(2020,	"Chevrolet",	"Silverado",	174298,	"Blue",	9000));

Scanner scan = new Scanner(System.in);
String again = "yes";

System.out.println("Welcome to the Dealer Dealership: Where Cash Deals!");

while (again.equalsIgnoreCase("yes")){
    dealer.printInventory();

    System.out.println("Enter your budget: $");
    double budget;
try{
    budget = scan.nextDouble();
} catch (Exception e){
    System.out.println("Invalid number. Please type digits only.");
    scan.nextLine();
    continue;
  }

dealer.searchByBudget(budget);

System.out.print("Enter the index of the car you want to buy ( or -1 to quit): ");
int index;
try{
    index = scan.nextInt();
} catch (Exception e){
    System.out.println("Invalid Selection. Please retry");
    scan.nextLine();
    continue;
  }

if(index == -1){
    System.out.println("Selection canceled.");}
 else{
 dealer.sellCar(index);}


System.out.print("Would you like to continue shopping? (yes or no):");
again = scan.next();

}
    
scan.close();
System.out.println("Thanks for shopping at Dealer Dealership! Where Cash Deals!");
    }
}
