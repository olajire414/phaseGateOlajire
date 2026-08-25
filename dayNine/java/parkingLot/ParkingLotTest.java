import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public  class ParkingLotTest{

    @Test
    
    public void testThatIHaveAnArrayOfParkingLotOfLengthTwentyAndEachParkingLotTakesACar(){
    
    //Given
    
    int [] parkingLot = {0,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19};
    
    int carNumber = 1;
    
    //When
    ParkingLotFunction Parking = new ParkingLotFunction();
    
    ParkingLotFunction.parkCar(parkingLot,carNumber);
    
     //Check
    int  expectedCarPerSlot = 1;
    
    int actualCarPerSlot = parkingLot[1];
        
    assertEquals(expectedCarPerSlot,actualCarPerSlot);
     
    
    }

     @Test
    
    public void testThatIHaveAnArrayOfParkingLotOfLengthTwentyAndACarIsRemovedFromSlotZero(){
    
    //Given
    
    int [] parkingLot = {0,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19};
    
    int carNumber = 0;
    
    //When
    ParkingLotFunction remove = new ParkingLotFunction();
    
    ParkingLotFunction.removeCar(parkingLot,carNumber);
    
     //Check
    int  expectedCarPerSlot = 0;
    
    int actualCarPerSlot = parkingLot[0];
        
    assertEquals(expectedCarPerSlot,actualCarPerSlot);
     
    
    }

    @Test
    
    public void testThatEmptyParkinglotDisplayed(){
    
    //Given
    
    int [] parkingLot = {0,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19};
    
    int carNumber = 0;
    
    //When
    ParkingLotFunction display = new ParkingLotFunction();
    
    ParkingLotFunction.displaySpace(parkingLot);
    
     //Check
    int  expectedCarPerSlot = 0;
    
    int actualCarPerSlot = parkingLot[0];
        
    assertEquals(expectedCarPerSlot,actualCarPerSlot);
     
    
    }




}

