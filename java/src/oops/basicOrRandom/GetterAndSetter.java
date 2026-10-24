package oops.basicOrRandom;
class Person
{
  private String name;
  private int age;
  public void setName(String name)
  {
    this.name = name;
  }
  public void setAge(int age)
  {
    if(age>=18)
    {
     this.age = age;
    }
    else
    {
      System.out.println("age must be above or equeal to 18");
    }
  }
  public int getAge()
  {
    return age;
  }
}
public class GetterAndSetter
{
    public static void main(String[] args) 
    {
        Person p1 = new Person();
        p1.setName("Mahesh");
        p1.setAge(-19);
        System.out.println(p1.getAge());
    }
}
