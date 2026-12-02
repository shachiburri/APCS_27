/*
 *	Author: David Neder
 *  Date: 11/17/26
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your pet peeve.");
        String peeve = sc.nextLine();
        System.out.println("Did you just say \"" + peeve + "\" is your pet peeve?\n \tWow how dare you. \\\\ Get out of here!");
    }
}