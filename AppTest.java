public class AppTest{
  public static void main(String[] args){
    int a = 10;
    int b = 20;
    int sum = a + b;

    System.out.println("Testing java Application");
    System.out.println("Value of a = "+a);
    System.out.println("Value of b = "+b);
    System.out.println("Value of Sum = "+sum);

    if (sum == 30){
      System.out.println("The test passed!...");
    }
    else{
      throw new RuntimeException("Test Failed!...");
    }
  }
}
