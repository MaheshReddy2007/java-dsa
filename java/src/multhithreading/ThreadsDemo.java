package multhithreading;
import java.lang.*;
public class ThreadsDemo 
{
  void display()
  {
    for(int i=0;i<=5;i++)
    {
      System.out.print(0+" ");
    }
  }
  public static void main(String[] args)
  {
    ThreadsDemo obj = new ThreadsDemo();
    obj.display();
    for(int i = 1; i <= 5; i++)
    {
      System.out.print(1+" ");
    }
    Thread currentThread = Thread.currentThread();
    System.out.println();
    System.out.println("Thread name:"+currentThread.getName());
    System.out.println("Thread id:"+currentThread.getId());
    System.out.println("Thread Priority:"+currentThread.getPriority());
    System.out.println("Thread alive:"+currentThread.isAlive());
    System.out.println("Thread is demon:"+currentThread.isDaemon());
    System.out.println("Thread state:"+currentThread.getState());
  }
}
