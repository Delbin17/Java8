package lamdaExpressionHandson;

public class LambdaExpressio {
    public static void main(String[] args) {

        Car benz=()-> System.out.print("this is From lamda Expression");


        benz.start();
    }
}
