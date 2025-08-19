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
          System.out.println("The only valid options are 'b', 'c', and 'p'");
          setMake();
    }   
    
  }

  public void setColor() {
    System.out.println("Select blue, green, or red (b,g,r):");
    switch(scanner.next().charAt(0)){
        case 'b':
            this.color = "blue";
            break;
        case 'g':
            this.color = "green";
            break;
        case 'r':
            this.color = "red";
            break;
        default:
          System.out.println("The only valid options are 'b', 'g', and 'r'");
        
    }
  }

}