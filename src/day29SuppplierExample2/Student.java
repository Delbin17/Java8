package day29SuppplierExample2;

public class Student {

    private String name;
    private  int age;

    public int getAge(){
        return age;
    }
    public String getName(){
        return  name;
    }

    Student(String name,int age){
        this.name=name;
        this.age=age;
    }


    @Override
    public String toString() {

        return "name  :"+getName()+"age :"+getAge();
    }
}
