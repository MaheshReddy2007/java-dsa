package oops.basicOrRandom;
class Person
{
    String name;
    String city;
    String fatherName;
    String motherName;
    Person()
    {
        this("No Name","No City","No Father Name","No Mother Name");
        System.out.println("Default constructor");
    }
    Person(String name)
    {
        this.name = name;
        System.out.println("single paramatrized constructor");
    }
    Person(String name,String city)
    {
        this(name);
        this.city = city;
        System.out.println("double paramatrized constructor");
    }
    Person(String name,String city,String fatherName)
    {
        this(name,city);
        this.fatherName = fatherName;
        System.out.println("three paramatrized constructor");
    }
    Person(String name,String city,String fatherName,String motherName)
    {
        this(name,city,fatherName);
        this.motherName = motherName;
        System.out.println("four paramatrized constructor");
    }
    void display()
    {
        System.out.println("Displaying Details!\n"+"Name : "+this.name+" \nCity : "+this.city+"\nFather Name : "+this.fatherName+"\nMother Name : "+this.motherName);
    }
}
public class ConstructorChanning 
{
    public static void main(String[] args)
    {
        Person p1 = new Person();
        p1.display();
    }
}
