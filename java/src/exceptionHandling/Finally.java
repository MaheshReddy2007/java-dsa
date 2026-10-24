package exceptionHandling;
public class Finally 
{
	public static void main(String[] args)
	{
		try
		{
		int a = 10,b = 0;
		System.out.println(a/b);
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
		finally
		{
			System.out.println("try is ended");
			//System.out.println("try is ended");
		}
		System.out.println("End of main");
	}
}
