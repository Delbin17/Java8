package day24PredicateChaningMethods;

import java.util.function.Predicate;

public class PredicateChaining {

    Predicate<String> campusInterview;
    Predicate<String> allClear;
    Predicate<Boolean> opposite;

    public  void orExample(){
        campusInterview=input->input.equalsIgnoreCase("yes");
        allClear=input1->input1.equalsIgnoreCase("No");
        System.out.println(campusInterview.or(allClear).test("yes"));
    }

    public  void andExample(){
        campusInterview=input->input.equalsIgnoreCase("yes");
        allClear=input1->input1.equalsIgnoreCase("No");
        System.out.println(campusInterview.and(allClear).test("Yes"));
    }

    public  void negateExample(){
        opposite=input->input;
        System.out.println(opposite.negate().test(false));
    }

    public static void main(String[] args) {

        PredicateChaining predicateChaining=new PredicateChaining();
       predicateChaining.andExample();
        predicateChaining.orExample();
        predicateChaining.negateExample();

    }
}
