package multhithreading;
class MyThread1 extends Thread
{
  @Override
  public void run()
  {
    for(int i=1;i<=20;i++)
    {
      System.out.print(0+" ");
      try
      {
      Thread.sleep(50);
      }
      catch(InterruptedException e)
      {
        System.out.println(e);
      }
    }
    System.out.println(Thread.currentThread().getName());
    System.out.println(Thread.currentThread().getPriority());
    System.out.println(Thread.currentThread().getState());
  }
}
class MyThread2 extends Thread
{
  @Override
  public void run()
  {
    for(int i=1;i<=20;i++)
    {
      System.out.println(1+" ");
      try
      {
        Thread.sleep(500);  
      }
      catch(InterruptedException e)
      {
        System.out.print(e);
      }
    }
    System.out.println(Thread.currentThread().getName());
    System.out.println(Thread.currentThread().getPriority());
    System.out.println(Thread.currentThread().getState());
  }
}
public class UsingThreadClass2 
{
  public static void main(String[] args) 
  {
      MyThread1 t1 = new MyThread1();
      t1.start();  // start() creates new thread 
      //t1.interrupt();
      MyThread2 t2 = new MyThread2();
      t2.start();  // run just call the run methods like normal method calling
      System.out.println(Thread.currentThread().getName());
      System.out.println(Thread.currentThread().getPriority());
      System.out.println(Thread.currentThread().getState());
  }
}
