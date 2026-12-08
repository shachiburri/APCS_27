/*
 *	Author: David Neder
 *  Date: 12/2/26
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a first name and last name with a space in the middle:");
		String s = sc.nextLine();
		System.out.println("The last name is: " + s.substring(s.indexOf(" ") + 1));
	}
}
