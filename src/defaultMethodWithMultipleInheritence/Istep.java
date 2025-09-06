package defaultMethodWithMultipleInheritence;

public interface Istep {
    default void  getadd(){
        System.out.print("from Istep");
    }
}
