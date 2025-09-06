package day23PredicateFunctionalInterface;

public class Eligiblity {
    public  boolean checkAge(int age){
        if(age<18)
            return false;
        return true;
    }
}
