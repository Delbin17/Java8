package lamdaExpressionHandson;

public class AnnonymsCar {
    public static void main(String[] args) {


        Car benz = new Car() {
            @Override
            public void start() {
                System.out.print("Annonyms Clas Start here");

            }
        };

        benz.start();

    }

        }
