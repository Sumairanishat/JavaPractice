package basics;

public class TypeConversion {
    public static void main(String[] args) {
        double largerNumber = 49.99;
        int smallerNumber = 35;
        System.out.println("largerNumber" + largerNumber);
        System.out.println("smaller Number" + smallerNumber);

        smallerNumber = (int) largerNumber;
        System.out.println("smallerNumber" + smallerNumber);
        largerNumber = smallerNumber;

        System.out.println("largerNumber" + largerNumber);

    }
}
