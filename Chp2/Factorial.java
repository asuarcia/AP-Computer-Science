// Aitor Suarez
// Chapter 02
// Homework 22
public class Factorial
{
	private int number;

	public Factorial()
	{
		number = 0;
	}

	public Factorial(int num)
	{
		number = num;
	}

	public int getFactorial()
	{
		int product = 1;
		for (int i = 1; i <= number; i++)
		{
			product *= i;
		}
		return product;
	}

	public String toString()
	{
		return number + "! Is " + getFactorial();
	}

	public String toString(int num)
	{
		number = num; // Updating the number parameter inside toString updates the instance variable directly, taking the place of a traditional set method.
		return number + "! Is " + getFactorial();
	}

	public static void main(String[] args)
	{
		Factorial test = new Factorial();
		System.out.println(test.toString(5));
		System.out.println(test.toString(4));
		System.out.println(test.toString(8));
		System.out.println(test.toString(6));
		System.out.println(test.toString(9));
		System.out.println(test.toString(3));
	}
}
