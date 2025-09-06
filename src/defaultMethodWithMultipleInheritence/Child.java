package defaultMethodWithMultipleInheritence;

import functionalInterfacewithInheritence.Ichild;

public class Child implements  Istep,Iparent{

    public  void  getadd(){
System.out.print("i will take");    }
    public static void main(String[] args) {
        Istep istep=new Child();
        istep.getadd();


    }


}

