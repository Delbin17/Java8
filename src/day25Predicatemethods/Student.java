package day25Predicatemethods;

public class Student {
    String name;
    int mark;
    Student(String nam,int mark){
        this.mark=mark;
        this.name=nam;
    }

    public int getMark() {
        return mark;
    }

    public void setMark(int mark){
        this.mark=mark;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
