package day23PredicateFunctionalInterface;

import java.util.function.Predicate;

public class Runner {
    public static void main(String[] args) {
        Eligiblity eligiblity=new Eligiblity();
        System.out.println(eligiblity.checkAge(18));

         Predicate<Integer> check=(age)-> age>=18;
         System.out.print(check.test(18));

    }
}
