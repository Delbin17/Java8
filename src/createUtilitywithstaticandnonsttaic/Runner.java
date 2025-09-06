package createUtilitywithstaticandnonsttaic;

public class Runner {
    public static void main(String[] args) {
        String n1="Celline";
        String n2="Maria";

        IstringUtill istringUtill=new IStringUtilImpl();
       String n= istringUtill.stringtoLowerCase(n1);
       String m=istringUtill.stringtoUpperCase(n2);
       System.out.print(n);
       System.out.print(m);

        //cretaereusableutilityInjava8 checkthis for java 8 code same for staticmethods

    }
}
