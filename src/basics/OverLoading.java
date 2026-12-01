package basics;
class Add{

    void Add( int a,int b){
        System.out.println(a+b);
    }
    void Add(double a,double b){
        System.out.println(a+b);
    }
    void Add(int a,int b,int c){
        System.out.println(a+b+c);
    }
    void Add(double a,double b,double c){
        int d = (int)a+(int)b+(int)c;
        System.out.println(d);
    }
}
public class OverLoading {
    public static void main(String[] args){
      Add a = new Add();
      a.Add(1,2,3);

      a.Add(4,5);
      a.Add(6.5,7.2,8.7);
    }
}
