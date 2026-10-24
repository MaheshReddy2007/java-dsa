package oops.abstraction;
abstract class Animal
{
  void sleeping()
  {
    System.out.println("Animal is sleeping");
  }
  void walking()
  {
    System.out.println("Animal is walking");
  }
  abstract void sound();
  abstract void animalWeight();
}
abstract class Lion extends Animal
{
  @Override
  void sound()
  {
    System.out.println("i am lion the king of jungle");
  }
  @Override
  void animalWeight()
  {
    System.out.println("Lion is 250 kG");
  }
  abstract void hunting();
}
class Tiger extends Lion
{
 @Override
  void sound()
  {
    super.sound();
  }
  @Override
  void hunting()
  {
    System.out.println("Tiger is hunting");
  }
}
class Pig extends Animal
{
  void sound()
  {
    System.out.println("i am pig");
  }
  void animalWeight()
  {
    System.out.println("pig weight is 500 kg");
  }
}
public class Abstraction1 
{
  public static void main(String[] args)
  {
    Tiger t1 = new Tiger();
    t1.sound();
    t1.sleeping();
    t1.hunting();

    Pig p1 = new Pig();
    p1.animalWeight();
    p1.sleeping();
  }
}
