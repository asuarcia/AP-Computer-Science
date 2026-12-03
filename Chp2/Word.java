// Aitor Suarez
// Chapter 02
// Homework 21
public class Word
{
	private String word;

	public Word()
	{
		word = "";
	}

	public Word(String s)
	{
		word = s; // Assigns the parameter string to the instance variable
	}

	public void setWord(String s)
	{
		word = s; // Updates the word attribute using the set method for the next test case
	}

	public char getFirstChar()
	{
		return word.charAt(0);
	}

	public char getLastChar()
	{
		return Character.toUpperCase(word.charAt(word.length() - 1));
	}

	public String getBackWards()
	{
		String back = "";
		for (int i = word.length() - 1; i >= 0; i--) // Loops backwards to construct the reversed string
		{
			back += word.charAt(i);
		}
		return back;
	}

	public String getVowels()
	{
		int count = 0;
		String lower = word.toLowerCase();
		for (int i = 0; i < lower.length(); i++) // Extracts each character in lowercase for vowel checking
		{
			char c = lower.charAt(i);
			if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u')
			{
				count++;
			}
		}
		
		if (count == 1) // Handles singular grammar for 1 vowel to match sample output format
		{
			return "There is 1 vowels in the word " + word + ".";
		}
		else
		{
			return "There are " + count + " vowels in the word " + word + ".";
		}
	}

 	public String toString()
 	{
 		return getFirstChar() + "\n" + getLastChar() + "\t//This is purposely an uppercase letter.\n" + getBackWards() + "\n" + word + "\n" + getVowels() + "\n";
	}

	public static void main ( String[] args )
	{
		Word test = new Word("Hello");
		System.out.println(test);

		test.setWord("World");
		System.out.println(test);

		test.setWord("JukeBox");
		System.out.println(test);

		test.setWord("LordoftheRings");
		System.out.println(test);

		test.setWord("IceCream");
		System.out.println(test);
	}
}
