package annonymsInnerClassUsingConcreteClass;

public class MainMethodArgument {
    public static void main(String[] args) {
        SupportClass supportClass=new SupportClass();
        supportClass.canManage(new IMethodArgument() {
            @Override
            public void manage() {
                System.out.print("hello can manage");
            }
        });

    }
}
