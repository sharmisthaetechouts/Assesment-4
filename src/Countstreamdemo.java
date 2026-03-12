
import java.util.*;

class Studentt{
    int age;

    Studentt(int age){
        this.age=age;
    }
}

public class Countstreamdemo {
    public static void main(String[] args) {
        Studentt s1=new Studentt(22);
        Studentt s2=new Studentt(30);
        Studentt s3=new Studentt(10);
        Studentt s4=new Studentt(1);
        Studentt s5=new Studentt(18);

        List<Studentt>list=new ArrayList<>();
        list.add(s1);
        list.add(s2);
        list.add(s3);
        list.add(s4);
        list.add(s5);



        long countage=list.stream().filter((n)->n.age>18).count();//Returns a stream consisting of the elements of this stream that match the given predicate.
        System.out.println(countage);


    }
}
