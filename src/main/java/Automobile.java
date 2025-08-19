import java.util.*;

class Automobile {
  private String make;
  private String color;

  public Automobile(){
    
  }

  private Scanner scanner = new Scanner(System.in);
  
  public Automobile(String make, String color) {
    this.make = make;
    this.color = color;
  }

  public String printMake() {
    return this.make;
  }

  public String printColor() {
    return this.color;
  }

  public void setMake() {

    System.out.println("Select Buick, Chevrolet, or Pontiac (b,c,p): ");
    switch(scanner.next().charAt(0)){
        case 'b':
            this.make = "Buick";
            break;
        case 'c':
            this.make = "Chevrolet";
            break;
        case 'p':
            this.make = "Pontiac";
            break;
        default:
    }
    this.make = scanner.next().charAt(0);    
    
  }

  public void setColor() {
    this.color = color;
  }

}