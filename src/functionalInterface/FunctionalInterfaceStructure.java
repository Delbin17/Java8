package functionalInterface;

@FunctionalInterface
public interface FunctionalInterfaceStructure {
//only one abstract method  can have other class
    abstract void run();

//normal method from object class
    int  hashCode();

    boolean equals(Object object);


}
