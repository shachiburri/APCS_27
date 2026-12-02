/*
 *	Author: David Neder
 *  Date: 11/17/26
*/

import pkg.*;
import java.util.*;

class starter {
    public static void main(String args[]) {
        Wizard[] wizards = new Wizard[100];
        Warrior[] warriors = new Warrior[100];

        for (int i = 0; i < 100; i++) {
            wizards[i] = new Wizard();
            warriors[i] = new Warrior();
        }

        int w = 0;
        int a = 0;

        while (w < 100 && a < 100) {
            wizards[w].attack(warriors[a]);
            if (warriors[a].isDead()) {
                a++;
            }
            if (a == 100) {
                break;
            }
            warriors[a].attack(wizards[w]);
            if (wizards[w].isDead()) {
                w++;
            }
        }

        if (w == 100) {
            System.out.println("Warriors won with " + (100 - a) + " left in their army.");
        } else {
            System.out.println("Wizards won with " + (100 - w) + " left in their army.");
        }
    }
}