package multhithreading;
class MyThreadClass extends Thread
{
  @Override
  public void run()
  {
    for(int i=0;i<=20;i++)
    {
      System.out.print(1+" ");
      try
      {
        Thread.sleep(50);
      }
      catch(InterruptedException e)
      {
        e.printStackTrace();
        System.out.println("Thread has been interrputed");
      }
    }
  }
}
public class ImplementatingByThreadClass 
{
  public static void main(String[] args)
  {
    MyThreadClass t1 = new MyThreadClass();
    t1.start();
    t1.interrupt();
    for(int i=0;i<=20;i++)
    {
      System.out.print(0+" ");
    }
  }
}
