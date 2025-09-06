package day25Predicatemethods;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Runner {

    public static void main(String[] args) {


        Student delbin=new Student("delbin",89);
        Student messi=new Student("messi",87);
        Student neymar=new Student("neymar",87);
        Student ronaldo=new Student("ronaldo",33);


        List<Student> list=new ArrayList<>();
        list.add(delbin);
        list.add(messi);
        list.add(neymar);
        list.add(ronaldo);

        Predicate<Student> lessThan40= arnlist->arnlist.getMark()<40;

        for (Student student:list){

            if (lessThan40.test(student)) {
                System.out.print(student.getName());
            }
        }

    }
}
