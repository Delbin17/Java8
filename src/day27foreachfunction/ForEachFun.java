package day27foreachfunction;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class ForEachFun {
    public static void main(String[] args) {
        List<Integer> list=new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);

        for (int i=0;i<list.size();i++){

            System.out.println(list.get(i)+" ");

        }
        System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");

        for (int x:list){
            System.out.println(x+" ");
        }
        System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");

        //Super means we can use parent class of integer
        Consumer<Object> consumer=input->System.out.println(input+"  ");

        list.forEach(consumer);
        System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");

        list.forEach(in->System.out.println(in+" "));

    }
}