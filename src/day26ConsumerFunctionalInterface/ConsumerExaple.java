package day26ConsumerFunctionalInterface;

import java.util.function.Consumer;

public class ConsumerExaple {



    public void vonsumerExample() {

      Consumer<String> wish= input->System.out.println(input+"1");


        Consumer<String> wish1= input->System.out.println(input+"2");
        wish.andThen(wish1).accept("hello");
    }
    public static void main(String[] args) {
        ConsumerExaple consumerExaple=new ConsumerExaple();
        consumerExaple.vonsumerExample();

    }
}
