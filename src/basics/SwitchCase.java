package basics;

public class SwitchCase {
    public static void main(String[] args) {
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
    }
}
