package CodeforAddValue;

public class Lambda {
    public static void main(String[] args) {
     Add add=   (a,b)->{return a+b;};

     System.out.print(add.add(11,9));

    }
}
