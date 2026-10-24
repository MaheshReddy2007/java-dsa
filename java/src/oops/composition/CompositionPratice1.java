package oops.composition;
class Person 
{
  String name;
  Address address;
  Person(String name,Address address)
  {
    this.name = name;
    this.address = address;
  }
  void displayDetails()
  {
    System.out.println("Name :"+name+"\nAddress :"+address.getAddress());
  }
}
class Address
{
  String dno;
  String cityName;
  String district;
  String state;
  long phoneNumber;
  Address(String dno,String cityName,String district,String state,long phoneNumber)
  {
    this.dno = dno;
    this.cityName = cityName;
    this.district = district;
    this.state = state;
    this.phoneNumber = phoneNumber;
  }
  String getAddress()
  {
    return dno+" "+cityName+" "+district+" "+state;
  }
}
public class CompositionPratice1 
{
  public static void main(String[] args)
  {
    Address address = new Address("2-89","Ubalanka","East_Godavari","Andhra Pradesh",766087323);
    Person p1 = new Person("Mahesh Reddy",address);
    p1.displayDetails();
  }
}
