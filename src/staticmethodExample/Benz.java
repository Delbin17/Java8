package staticmethodExample;

import defaultMethodsinFunctionalInterface.IBrowser;

public class Benz implements Icar {

    static  void start(){
        System.out.print("car is from benz");
    }
    public static void main(String[] args) {
        Benz.start();

        Icar.start();


    }
}
