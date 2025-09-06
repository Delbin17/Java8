package day29SuppplierExample2;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class SupplierFuncrional {

    public static void main(String[] args){
        Student student=new Student("Messi",30);
        Student student1=new Student("ronaldo",40);
        List<Student> list=new ArrayList<>();
        list.add(student1);
        list.add(student);

//list.forEach(input->System.out.print(input));

        Supplier<List<Student>> supplier=()->list;
        System.out.print(supplier.get());



    }

}
