/*package basics;

import java.util.Scanner;

public class JuiceCount {
    public static void main(String[] args) {

        int highestDrink = 15;
        int totalNumber = 1;
        int children = 2;
        int presentDrink = highestDrink;
        while(presentDrink>=1){
        System.out.println("present drink :" + presentDrink);
        System.out.println("the total number of " + presentDrink + "th drink is :"+ totalNumber);
        int calculateDrinks = totalNumber;
        System.out.println("enter the number of "+ presentDrink + "th drinks you have:");
        Scanner noOfDrinks = new Scanner(System.in);
        int moreDrinks = calculateDrinks - noOfDrinks.nextInt();
        System.out.println("the number of " + presentDrink + "th drinks you need more are:"+ moreDrinks );
        System.out.println("--------------------------------------------------");
        presentDrink = presentDrink-1;
        totalNumber = totalNumber*2;
        }

        presentDrink = highestDrink;

    }

}*/

package basics;

import java.util.Scanner;

public class JuiceCount {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] inventory = new int[16];
        int[] required = new int[16];
        int[] moreNeeded = new int[16];

        // Enter existing inventory
        for (int i = 1; i <= 15; i++) {
            System.out.print("Enter drinks you have at level " + i + ": ");
            inventory[i] = sc.nextInt();
        }

        // Start with one Level 15 drink
        required[15] = 1;

        // Calculate backwards from level 15 to level 1
        for (int i = 15; i >= 1; i--) {

            moreNeeded[i] = Math.max(0, required[i] - inventory[i]);

            if (i > 1) {
                required[i - 1] = moreNeeded[i] * 2;
            }
        }

        // Display results
        System.out.println("\n----- DRINK REQUIREMENTS -----");

        for (int i = 1; i <= 15; i++) {
            System.out.println("Level " + i +
                    " : Need " + moreNeeded[i] + " more drinks");
        }

        sc.close();
    }
}

