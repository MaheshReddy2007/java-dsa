package exceptionHandling;
import java.util.Scanner;
public class TryWithMultipleCathBlcks
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter arrary size");
        int size = sc.nextInt();
        int[] arr = new int[size];
        try
        { 
          int n = Integer.parseInt(sc.nextLine());
          System.out.println("Enter array elements");
          for(int i=0; i<arr.length;i++)
            {
              arr[i] = sc.nextInt();
            }
          for(int i = 0;i<arr.length;i++)
          {
            arr[i] = arr[i]/n;
          }
          System.out.println();
          for(int i=0;i<=arr.length;i++)
            {
              System.out.print(arr[i]+" ");
            }
        }
        catch(NumberFormatException e)
        {
          System.out.println("PLEASE END ONLY NUMBERS"+" '\n' \n"+e);
        }
        catch(IndexOutOfBoundsException e)
        {
          System.out.println("you are accessing unavailable data");
        }
        catch(Exception e)
        {
          System.out.println("something went wrong unabale to find expection");
        }
        finally
        {
          System.out.println("thank you for using our serverses!");
        }
        System.out.println("End!");
    }
}
