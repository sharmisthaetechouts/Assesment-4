import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Studenttt{
    int age;
    String name;

    Studenttt(int age,String name){
        this.age=age;
        this.name=name;

    }

}

public class ListtoMap {
    public static void main(String[] args) {
        Studenttt s1=new Studenttt(21,"Rahul");
        Studenttt s3=new Studenttt(2,"Kishor");
        Studenttt s2=new Studenttt(21,"Mohit");
        Studenttt s4=new Studenttt(19,"Aryan");
        Studenttt s5=new Studenttt(21,"Rahul");

        List<Studenttt> list=new ArrayList<>();
        list.add(s1);
        list.add(s2);
        list.add(s3);
        list.add(s4);
        list.add(s5);

        Map<Integer,String>Convertedmap=list.stream().collect(Collectors.toMap(s->s.age,s->s.name,(a,b)->a)); //(a,b)->a handles duplicate
        System.out.println(Convertedmap);
    }
}
