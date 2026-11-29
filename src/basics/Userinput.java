package basics;

import java.util.Scanner;

public class Userinput {
    public static void main(String[] args) {
        System.out.println("how are you?");
        Scanner input = new Scanner(System.in);
        System.out.print(input.nextLine());// next line reads entire line entered bu user
        input.close();
    }
}
