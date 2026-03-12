import java.util.*;

class Student{
    String name;
    int age;

    Student(String name, int age){
        this.name=name;
        this.age=age;
    }
}

public class SortCustomeObject {
    public static void main(String args[]){
        Student s1=new Student("Sharmistha",22);
        Student s2=new Student("JD",25);
        Student s3=new Student("AR",18);

        List<Student> list=new ArrayList<>();
        list.add(s1);
        list.add(s2);
        list.add(s3);


        list.sort((std1,std2)->std1.name.compareTo(std2.name));
        list.sort((std1,std2)->std1.age-std2.age);

        for(Student s:list){
            System.out.println(s.name +" " +s.age);
        }





    }

}
