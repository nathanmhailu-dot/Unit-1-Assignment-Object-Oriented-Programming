// import static org.junit.jupiter.api.Assertions.assertEquals;

// import org.junit.jupiter.api.Test;

import java.util.*;

public class Main {
  private static int numCars;

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    ArrayList<Automobile> cars = new ArrayList<Automobile>();

    System.out.println("How many cars do you want to consider? ");
    numCars = scanner.nextInt();

    scanner.nextLine();

    System.out.println(numCars);

    for (int i = 0; i < numCars; i++) {
      // create a new car and add it to the list
      Automobile car = new Automobile();
      car.setMake();
      car.setColor();
      System.out.println(car.printMake() + " " + car.printColor());
      cars.add(car);
    }

    /*
     * for (Automobile car : cars) {
     * System.out.println(car.printMake());
     * }
     */

  }

}