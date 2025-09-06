package day28supplierexample;

import java.util.Calendar;
import java.util.function.Supplier;

public class SupplierExample {
    public static void main(String[] args) {


//SupplierExample supplierExample=new SupplierExample();
//System.out.print(supplierExample.get());
//    }
//    @Override
//    public Object get() {
//        Calendar calendar=Calendar.getInstance();
//        return calendar.getTime();
//    }
//
//        Supplier<Object> supplier = new Supplier<Object>() {
//
//
//            @Override
//            public Object get() {
//                Calendar calendar = Calendar.getInstance();
//                return calendar.getTime();
//            }
//
//        };
//        SupplierExample supplierExample=new SupplierExample();
//        System.out.print(supplier.get());
//

       Supplier<Object> supplier= ()->{Calendar calendar= Calendar.getInstance();
        return calendar.getTime();};
       System.out.print(supplier.get());
       


    }
}
