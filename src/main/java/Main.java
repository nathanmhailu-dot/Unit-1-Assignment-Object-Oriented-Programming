// import static org.junit.jupiter.api.Assertions.assertEquals;

// import org.junit.jupiter.api.Test;

import java.util.Scanner;

public class Main {
  private static int numCars;
  
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    Automobile car1 = new Automobile();
    
    System.out.println("How many cars do you want to consider? ");
    numCars = scanner.nextInt();
    
    scanner.nextLine();

    System.out.println(numCars);

    for (int i = 0; i < numCars; i++){
      System.out.println("Select Buick, Chevrolet, or Pontiac (b,c,p): ");
      car1.setMake(scanner.nextLine());
    }

  }

  // @Test
  // void addition() {
  //     assertEquals(2, 1 + 1);
  // }
}  