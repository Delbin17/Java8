package defaultMethodsinFunctionalInterface;



public class Chrome implements  IBrowser{
    @Override
    public void browse() {

    }

    public static void main(String[] args) {
        IBrowser browser=new Chrome();
        browser.play();
    }
}
