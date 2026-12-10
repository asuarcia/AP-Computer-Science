/* Aitor Suarez
   Chp 02
   Program 8 */

public class Magpie4 {
   /**
    * Helper method to remove common ending punctuation (., !, ?)
    * @param statement the trimmed statement
    * @return statement without trailing punctuation
    */
   private String stripEndingPunctuation(String statement) {
      statement = statement.trim();
      if (statement.length() > 0) {
         String lastChar = statement.substring(statement.length() - 1);
         if (lastChar.equals(".") || lastChar.equals("!") || lastChar.equals("?")) {
            statement = statement.substring(0, statement.length() - 1).trim();
         }
      }
      return statement;
   }

   /**
    * Take a statement with "I want ..." and transform it into "I would like ... too!"
    * @param statement the user statement, assumed to contain "I want"
    * @return the transformed statement
    */
   private String transformIWantStatement(String statement) {
      statement = stripEndingPunctuation(statement);
      int psn = findPhrase(statement, "I want", 0);
      String restOfStatement = statement.substring(psn + "I want".length()).trim();
      return "I would like " + restOfStatement + " too!";
   }

   /**
    * Take a statement with "Would you like to _ with me?" and transform it into
    * "When would you like me to _ with you?"
    * @param statement the user statement, assumed to contain "Would you like to" and "with me"
    * @return the transformed statement
    */
   private String transformWouldYouLikeStatement(String statement) {
      statement = stripEndingPunctuation(statement);
      int psnOfStart = findPhrase(statement, "would you like to", 0);
      int psnOfEnd = findPhrase(statement, "with me", psnOfStart + "would you like to".length());
      String restOfStatement = statement.substring(psnOfStart + "would you like to".length(), psnOfEnd).trim();
      return "When would you like me to " + restOfStatement + " with you?";
   }

   /**
    * Part b: Take a statement with "I like ..." and prompt the user to share more.
    * @param statement the user statement, assumed to contain "I like"
    * @return the transformed statement
    */
   private String transformLikeStatement(String statement) {
      statement = stripEndingPunctuation(statement);
      int psn = findPhrase(statement, "I like", 0);
      String restOfStatement = statement.substring(psn + "I like".length()).trim();
      return "What do you enjoy most about " + restOfStatement + "?";
   }

   /**
    * Part b: Take a statement with "I dislike ..." and ask why they dislike it.
    * @param statement the user statement, assumed to contain "I dislike"
    * @return the transformed statement
    */
   private String transformDislikeStatement(String statement) {
      statement = stripEndingPunctuation(statement);
      int psn = findPhrase(statement, "I dislike", 0);
      String restOfStatement = statement.substring(psn + "I dislike".length()).trim();
      return "Why do you dislike " + restOfStatement + "? Tell me more.";
   }

   /**
    * Part c: Searches for the common phrase "you are", removes ending punctuation,
    * uses part of the statement, and returns a conversational response.
    * @param statement the user statement, assumed to contain "you are"
    * @return the transformed statement
    */
   private String transformYouAreStatement(String statement) {
      statement = stripEndingPunctuation(statement);
      int psn = findPhrase(statement, "you are", 0);
      String restOfStatement = statement.substring(psn + "you are".length()).trim();
      return "Why do you think I am " + restOfStatement + "?";
   }

   /**
    * Gives a response to a user statement
    * @param statement the user statement
    * @return a response based on the rules given
    */
   public String getResponse(String statement) {
      String response = "";
      if (statement.indexOf("math") >= 0 ||
          statement.indexOf("science") >= 0) {
         response = "Is that your favorite class?";
      }
      else if (statement.indexOf("Newtown High School") >= 0) {
         response = "Newtown High School is the best school!";
      }
      else if (statement.indexOf("hamburger") >= 0) {
         response = "That sounds yummy, tell me more.";
      }

      // Responses which require transformations
      else if (findPhrase(statement, "I want", 0) >= 0) {
         response = transformIWantStatement(statement);
      }
      else if (findPhrase(statement, "Would you like", 0) >= 0) {
         response = transformWouldYouLikeStatement(statement);
      }
      else if (findPhrase(statement, "I dislike", 0) >= 0) {
         response = transformDislikeStatement(statement);
      }
      else if (findPhrase(statement, "I like", 0) >= 0) {
         response = transformLikeStatement(statement);
      }
      else if (findPhrase(statement, "you are", 0) >= 0) {
         response = transformYouAreStatement(statement);
      }
      else {
         response = getRandomResponse();
      }
      return response;
   }

   /**
    * Search for one word in phrase. The search is not case sensitive. This
    * method will check that the given goal is not a substring of a longer
    * string (so, for example, "I know" does not contain "no").
    * @param statement the string to search
    * @param goal the string to search for
    * @param startPos the character of the string to begin the search at
    * @return the index of the first occurrence of goal in statement or -1 if
    * it's not found
    */
   private int findPhrase(String statement, String goal, int startPos) {
      String phrase = statement.trim().toLowerCase();
      goal = goal.toLowerCase();

      int position = phrase.indexOf(goal, startPos);

      while (position >= 0) {
         String before = " ", after = " ";
         if (position > 0) {
            before = phrase.substring(position - 1, position);
         }
         if (position + goal.length() < phrase.length()) {
            after = phrase.substring(position + goal.length(), position + goal.length() + 1);
         }

         if (((before.compareTo("a") < 0) || (before.compareTo("z") > 0)) &&
             ((after.compareTo("a") < 0) || (after.compareTo("z") > 0))) {
            return position;
         }

         position = phrase.indexOf(goal, position + 1);
      }
      return -1;
   }

   /**
    * Get a default greeting
    * @return a greeting
    */
   public String getGreeting() {
      return "Hello, let's talk. Type in \"Bye\" to end our chat";
   }

   /**
    * Pick a default response to use if nothing else fits.
    * @return a non-committal string
    */
   private String getRandomResponse() {
      final int NUMBER_OF_RESPONSES = 6;

      int whichResponse = (int)(Math.random() * NUMBER_OF_RESPONSES);
      String response = "";

      if (whichResponse == 0) {
         response = "Interesting.";
      }
      else if (whichResponse == 1) {
         response = "Okay.";
      }
      else if (whichResponse == 2) {
         response = "I haven't heard that before.";
      }
      else if (whichResponse == 3) {
         response = "What else could you tell me about that?";
      }
      else if (whichResponse == 4) {
         response = "Where did you hear that?";
      }
      else if (whichResponse == 5) {
         response = "Please, go on.";
      }

      return response;
   }
}