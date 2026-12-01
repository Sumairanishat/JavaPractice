package basics;

class  fruit{
    String fruitName;

    fruit(String fruitName){
        this.fruitName = fruitName;
        System.out.println(fruitName);
    }
}
class Movie{
    String movieName;

}
public class Oops{
    public static void main(String args[]){
        fruit banana = new fruit("Banana");
        Movie avengers = new Movie();
    }

}
