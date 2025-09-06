package day22methodsInFUnctionInterface;

import java.util.function.Function;

public class AndThenCompose {
    public static void main(String[] args) {


        Function<String,String> tenth=study->{
            System.out.println("first complete 10th");
            return "";
        };

        Function<String,String> eleventh=study->{
            System.out.println("then complete 11th");
            return "";
        };

       // tenth.apply("");
       // eleventh.apply("hi");
//to perform first tenth
        tenth.andThen(eleventh).apply("");
        System.out.println("...................");
//to perform tenth next
        tenth.compose(eleventh).apply(" hello");

    }
}
