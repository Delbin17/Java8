package defaultMethodsinFunctionalInterface;

public class FireFox implements IBrowser {
    @Override
    public void browse() {
        System.out.print("firefox browser");
    }

    @Override
    public void play() {
        System.out.print("fire fox play");
    }

    public static void main(String[] args) {
        IBrowser browser=new FireFox();
        browser.play();

}
}