package oops.basicOrRandom;
class Animal
{
    String type;
    String age;
    String same = "i am Animal";
    Animal()
    {
        System.out.println("Animal Constructor!");
    }
    Animal(String type)
    {
        this.type = type;
    }
}
class Tiger extends Animal
{
    String same = "i am Tiger";
    Tiger()
    {
        super();
        System.out.println("Tiger Constructor!");
        System.out.println("Both parent and child class variable with same variable name");
        System.out.println(super.same);
        System.out.println(this.same);
    }
    Tiger(String type)
    {
        super(type);
        System.out.println("type :"+this.type);
    }
}
public class Super 
{
    public static void main(String[] args)
    {
        Tiger t1 = new Tiger();
        //Tiger t2 = new Tiger("Bengal Tiger");
    }
}
