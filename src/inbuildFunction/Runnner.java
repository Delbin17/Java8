package inbuildFunction;

import staticmethodExample.Icar;

import java.util.function.Function;

public class Runnner {

public void annonyms() {
    Function1 function1 = new Function1() {
        public String apply(int num) {
            return num + "hi";
        }
    };
   System.out.print(function1.apply(10));
}
    public void lambda() {
        Function<Integer, String> f = num -> num + "hello";
        System.out.print(f.apply(20));
    }

    public void lambdaexp(){

      Function<Integer, Integer> mo=r-> r*80;
      System.out.print(mo.apply(23));
    }
    public void lambaUpercase(){
        Function<String, String> upper= str-> str.toUpperCase();
        System.out.print(upper.apply("lionel messi"));
    }

    public static void main(String[] args) {
      Runnner runnner=new Runnner();
        //  runnner.annonyms();
       //   runnner.lambda();
        MoneyConv moneyConv=new MoneyConv();
        moneyConv.usdToInr(23);
        runnner.lambdaexp();
        runnner.lambaUpercase();

    }


        }



