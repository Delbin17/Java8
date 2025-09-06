package CodeforAddValue;

public class AnnonymsClass {
    public static void main(String[] args) {


        Add add = new Add() {
            @Override
            public int add(int a, int b) {
              //  System.out.print(add(11,11));
                 return a + b;
            }
        };
        System.out.print(add.add(12,1));


    }
}
