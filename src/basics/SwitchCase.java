package basics;

import java.util.Arrays;

public class SwitchCase {
    public static void main(String[] args) {
        String name = new String("sumaira nishat");
        System.out.println("name :" + name); /* another way of creating strings */
        String mode = "light";
        switch (mode){
            case "dark" :
                System.out.println("dark");
                break;
            case "light":
                System.out.println("light");
                break;
            default:
                System.out.println("default");
        }
        if(mode.equals("dark")){
            System.out.println("dark");
        }else if(mode.equals("light")){
            System.out.println("light");
        }else{
            System.out.println("default");
        }
        System.out.println(capitalizingMode(mode));
        String[] fruits = {"banana", "apple", "orange"};
        String[] sports = new String[5];
        System.out.println("fruits :" + Arrays.toString(fruits)); //correct way of printing cpntents of array
        System.out.println("sports :" + sports);
    }
    static String capitalizingMode(String mode){
        return mode.toUpperCase();
    }
}
