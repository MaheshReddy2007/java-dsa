package oops.inheritance;
sealed class Account permits Owner
{
  double balance = 10000;
  void getBalance()
  {
    System.out.println("Balance left : "+ balance);
  }
  void totalSalesToday()
  {
    System.out.println("Today Sales: 100 \nTotal earnings: 25000");
  }
}
final class Person
{
  String name;
  int age;
  Person(String name,int age)
  {
    this.name = name;
    this.age = age;
  }
  void getDetails()
  {
    System.out.println("Name :"+ name);
    System.out.println("Age :"+ age);
  }
}
class Customer
{
  Person person;
  Customer(Person person)
  {
    this.person = person;
  }
  void order()
  {
    System.out.println("customer is ordering");
  }
  void getPersonDetails()
  {
    person.getDetails();
  }
}
final class Owner extends Account 
{
  Person person;
  Owner(Person person)
  {
    this.person = person;
  }
}
public class HowToPreventInheritance 
{
  public static void main(String[] args)
  {
    // Account a1 = new Account();
    // a1.getBalance();

    Person person1 = new Person("Mahesh",19);
    Customer c1 = new Customer(person1);
    c1.getPersonDetails();
    c1.order();

    System.out.println();
    
    Person person2 = new Person("Nallamilli Mahesh Reddy",19);
    Owner o1 = new Owner(person2);
    o1.getBalance();
    o1.totalSalesToday();
  }
}
