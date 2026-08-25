import java.util.Scanner;
public class ParkingLotFunction{

public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] parkingLot = new int[20];

        int choice;
        
       
        do {
        
         String menu = """
         
         Parking Lot Menu
           
         1. Park a car
         2. Remove a car
         3. Display parking 
         4. Exit         
         5. Enter choice
         
         """;
         
         System.out.println(menu);
         
                       
           
    choice = input.nextInt();

    switch (choice) {

    case 1:
        System.out.print("Enter car number: ");
        int carNumber = input.nextInt();

        parkCar(parkingLot, carNumber);
        break;

    case 2:
        System.out.print("Enter car number to remove: ");
        int removeNumber = input.nextInt();

        removeCar(parkingLot, removeNumber);
        break;

    case 3:
        displaySpace(parkingLot);
        break;

    case 4:
        System.out.println("Exit");
        break;

    default:
        System.out.println("Invalid choice.");
}

} while (choice != 4);


}


    public static void parkCar(int [] parkingLot, int carNumber){


     for (int index = 0; index < parkingLot.length; index++) {

    if (parkingLot[index] == 0) {

    parkingLot[index] = carNumber;

    

               
            }
       }
    System.out.println("Car parked at a slot " );

}

    public static void removeCar(int [] parkingLot, int carNumber){

    for (int index = 0; index < parkingLot.length; index++) {

    if (parkingLot[index] == carNumber){
    
    parkingLot[index] = 0;
              
            }
        }
    System.out.println( "Car removed from slot ");


}


    public static void displaySpace(int [] parkingLot){


            for (int index = 0; index < parkingLot.length; index++) {

            if (parkingLot[index] == 0) {
            
            System.out.println("Slot is remaining");
            }
            
          
        }
        
        
    }

}
