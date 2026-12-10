/*
   * Author: David Neder
   * Date: 12/8/26
   * Collaborator(s): -
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
      Scanner sc = new Scanner(System.in);
      System.out.println("Please enter a sentence:");
      String sentence = sc.nextLine() + " ";
      System.out.println("Here's your sentence in Pig Latin!");
      System.out.println(translate(sentence));
	}
   public static String translate(String sentence) {
      String word = "";
      String vowels = "aeiouAEIOU";
      String result = "";
      while (sentence.indexOf(" ") != -1) {
         word = sentence.substring(0, sentence.indexOf(" "));
         sentence = sentence.substring(sentence.indexOf(" ") + 1);
         if (word.length() == 1 || vowels.indexOf(word.substring(0, 1)) != -1) {
            word = word + "-way";
         } else if (vowels.indexOf(word.substring(1, 2)) != -1) {
            word = word.substring(1) + "-" + word.substring(0, 1) + "ay";
         } else if (word.length() == 2) {
            word = word + "-ay";
         } else {
            word = word.substring(2) + "-" + word.substring(0, 2) + "ay";
         }
         result = result + word + " ";
      }
      return result;
   }
}
