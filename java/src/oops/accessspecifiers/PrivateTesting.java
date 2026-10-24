package oops.accessspecifiers;
class PrivateVariables
{
    private String name ;
    public PrivateVariables(String name) 
    {
        this.name = name;
    }

}
public class PrivateTesting 
{
    public static void main(String[] args) 
    {
        PrivateVariables p1 = new PrivateVariables("mahi");
      //  System.out.println(PrivateVariables.name);

        System.out.println("Public :"+Parent1.publicName);
        System.out.println("protected :"+Parent1.protectedName);
        System.out.println("default :"+Parent1.defaultName);
        //System.out.println("private :"+Parent1.privateName);
    }
}
