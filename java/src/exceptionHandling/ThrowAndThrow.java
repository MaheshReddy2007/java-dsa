package exceptionHandling;
class ThrowsAndThrow
{
  public static void main(String[] args) 
  {
     try
     {
        method1();
     }
     catch(Exception e)
     {
       System.out.println(e);
     }
    System.out.println("End of main");
  }
  static void method1() throws Exception
  {
    method2();
    System.out.println("End of method 1");
  }
  static void method2() throws Exception 
  {
    // try
    // {
       int a = 5,b = 0;
       if(b==0)
       {
         throw new Exception("b cannot be zero 00000000000");
       }
       System.out.println(a/b);
    // }
    // catch(ArithmeticException e)
    // {
    //   System.out.println(e);
    // }
    System.out.println("End of method 2");
  }
}