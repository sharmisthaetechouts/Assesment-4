import java.util.*;
import java.util.stream.Collectors;

class Employeee{
    String department;
    String name;

    Employeee(String department,String name){
        this.department=department;
        this.name=name;
    }
    public String getdepartment(){
        return department;
    }
}
public class Groupemployee {
    public static void main(String[] args) {
        List<Employeee>list=new ArrayList<>();
        Employeee e1=new Employeee("IT","Sharmistha");
        Employeee e2=new Employeee("Finance","mistha");
        Employeee e3=new Employeee("marketing","Shar");

        list.add(e1);
        list.add(e2);
        list.add(e3);


        Map<String,Long> count=list.stream().collect(Collectors.groupingBy(Employeee::getdepartment,Collectors.counting()));
        System.out.println(count);
    }
}
