package exceptionHandling;
public class Praticing1 
{
  static void method() throws Exception
  {
    method1();
    System.out.println("End of method");
  }
  static void method1() throws Exception
  {
    int a = 100,b = 0;
    if(b==0)
    {
      throw new Exception("b cannot be zero");
    }
    System.out.println("Result"+a/b);
    System.out.println("End of method1");
  }
  public static void main(String[] args)
  {
      try
      {
        method();
      }
      catch(Exception e)
      {
        System.out.println("Exception from the methods "+e);
      }
      System.out.println("End of main");
  }
}
