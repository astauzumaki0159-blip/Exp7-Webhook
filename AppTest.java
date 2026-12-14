public class AppTest{
  public static void main(String[] args){
    int a = 10;
    int b = 20;
    int multiplication = a * b;

    System.out.println("Testing java Application");
    System.out.println("Value of a = "+a);
    System.out.println("Value of b = "+b);
    System.out.println("Calculated multiplication = "+multiplication);

    if (multiplication != 0){
      System.out.println("The test passed!...");
    }
    else{
      throw new RuntimeException("Test Failed!...");
    }
  }
}
