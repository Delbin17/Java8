package CodeforAddValue;

public class Runner {
    public static void main(String[] args) {
        Add add=new AddImpl();
        // add.add(1,2);
        System.out.print(add.add(10,20));
    }
}
