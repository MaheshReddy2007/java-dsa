package oops.basicOrRandom;
class Person
{
    private String name;
    private int age;
    private String gender;
    public Person()
    {
        this("unknown",0,"unknown");
        System.out.println("no parametrized constructore");
    }
    public Person(String name,int age,String gender)
    {
        this.name = name;
        this.age = age;
        this.gender = gender;
        System.out.println("name:"+this.name+" age:"+this.age+" gender:"+this.gender);
        System.out.println("3 parmetrized constrcuctore");
    }
    public String getName()
    {
        return this.name;
    }
    public int getAge()
    {
        return this.age;
    }
    public String getGender()
    {
        return this.gender;
    }
}
public class ConstructoreOverLoadingAndConstructoreChaning 
{
    public static void main(String[] args)
    {
        Person Mahesh = new Person();
        System.out.println("Accesing form main\n"+"Name:"+Mahesh.getName()+
        "\nAge:"+Mahesh.getAge()+"\nGeder:"+Mahesh.getGender());
    }
}
