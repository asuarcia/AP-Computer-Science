// Aitor Suarez
// Chapter 02
// Homework 23
public class LoopStats
{
	private int start;
	private int stop;

	public LoopStats()
	{
		start = 0;
		stop = 0;
	}

	public LoopStats(int beg, int end)
	{
		start = beg;
		stop = end;
	}

	public void setNums(int beg, int end)
	{
		start = beg;
		stop = end;
	}

	public int getEvenCount()
	{
		int count = 0;
		for (int i = start; i <= stop; i++) // Loops through the range from start to stop inclusive
		{
			if (i % 2 == 0)
			{
				count++;
			}
		}
		return count;
	}

	public int getOddCount()
	{
		int count = 0;
		for (int i = start; i <= stop; i++) // Loops through the range to count odd numbers
		{
			if (i % 2 != 0)
			{
				count++;
			}
		}
		return count;
	}

	public int getTotal()
	{
		int sum = 0;
		for (int i = start; i <= stop; i++) // Accumulates the sum of all numbers in the range
		{
			sum += i;
		}
		return sum; // Returns the total sum calculated
	}

	public String toString()
	{
		return start + " " + stop + "\ntotal " + getTotal() + "\neven count " + getEvenCount() + "\nodd count " + getOddCount() + "\n";
	}

	public static void main ( String[] args )
	{
		LoopStats stats = new LoopStats(1, 5); // Initializes the single object with the first test case
		System.out.println(stats);

		stats.setNums(2, 8); // Updates the start and stop attributes for the second test case
		System.out.println(stats);

		stats.setNums(5, 15); // Updates the start and stop attributes for the final test case
		System.out.println(stats);
	}
}
