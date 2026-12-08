/*
 *	Author: David Neder
 *  Date: 12/2/26
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a word:");
		String s = sc.nextLine();
		System.out.println("Letter by letter:");
		for (int i = 0; i < s.length(); i++) {
			System.out.println(i + " " + s.substring(i,i+1));
		}
	}
}
