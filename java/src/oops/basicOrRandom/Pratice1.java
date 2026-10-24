package oops.basicOrRandom;

class Bank
{
  private String accountName;
  private String accountNumber;
  private double balance;
  private long phoneNumber;
  //constructor
  // Bank()
  // {

  // }
  Bank(String accountNumber,long phoneNumber)
  {
    this.accountNumber = accountNumber;
    this.phoneNumber = phoneNumber;
  }
  Bank(String accountName,String accountNumber,double balance,long phoneNumber)
  {
    this.accountName = accountName;
    this.accountNumber = accountNumber;
    this.balance = balance;
    this.phoneNumber = phoneNumber;
  }
  void details()
  {
    System.out.println("AccountName:"+this.accountName+"\nAccountNumber:"+this.accountNumber+"\nBalance:"+this.balance+"\nPhoneNumber:"+this.phoneNumber);
  }
}
public class Pratice1 
{
  public static void main(String[] args) 
  {
      Bank MaheshReddy = new Bank("24p31a4438",766087326);
      MaheshReddy.details();
      System.out.println("-------------");
      Bank AcchiReddy = new Bank("Nallamilli Acchi Reddy","24P31A4438",5000000,991219936);
      AcchiReddy.details();
  }
}
