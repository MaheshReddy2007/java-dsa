package oops.inheritance;
class Parent1
{
  void greet()
  {
    System.out.println("hi i am parent");
  }
  void display()
  {
    System.out.println("parent");
  }
}
class Child1 extends Parent1
{
    @Override
    void display() {
        super.display();
    }
  @Override
  void greet()
  {
    System.out.println("hi i am child");
  }
}
public class MethodOverridingAndBinding 
{
  public static void main(String[] args) 
  {
      Parent1 p1 = new Parent1();
      p1.greet();
      Parent1 p2 = new Child1();
      p2.greet();
  }
}
