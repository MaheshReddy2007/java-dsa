package exceptionHandling;
import java.util.Scanner;
public class Praticing2 
{
  static int addTwoNumbers() throws Exception
  {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the value of a");
    int a = sc.nextInt();
    System.out.println("Enter the value of b");
    int b = sc.nextInt();
    if(a<b)
    {
      throw new IllegalArgumentException();
    }
    return a-b;
  }
  public static void main(String[] args)
  {
    Scanner sc = new Scanner(System.in);
      try
      {
        int result = addTwoNumbers();
        System.out.println(result);
      }
      catch(Exception e)
      {
        System.out.println(e);
        System.out.println(e.getMessage());
      }
      finally
      {
        System.out.println("End of try block");
      }
      System.out.println("end of main");
  }
}
