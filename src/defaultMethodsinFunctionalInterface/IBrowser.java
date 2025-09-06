package defaultMethodsinFunctionalInterface;

public interface IBrowser {

    void browse();
    //void play();    affect all so use default method

    default  void play(){
        System.out.print("start play");
    }
}
