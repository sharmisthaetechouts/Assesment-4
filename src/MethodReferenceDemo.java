import java.util.*;
class Employee{
    String name;
    Double salary;

    Employee(String name,double salary){
        this.name=name;
        this.salary=salary;
    }

    public String getName(){
        return name;
    }
    public double getSalary(){
        return salary;
    }
}
public class MethodReferenceDemo {
    public static void main(String[] args) {
        Employee e1=new Employee("TREDF",98765);
        Employee e2=new Employee("hjuyt", 8930);
        Employee e3=new Employee("TREDweF",765);
        Employee e4=new Employee("hjuyewt", 630);
        Employee e5=new Employee("TREDweF",9875);
        Employee e6=new Employee("hjuoklyt", 6748930);

        List<Employee>list=new ArrayList<>();

        list.add(e1);
        list.add(e2);
        list.add(e3);
        list.add(e4);
        list.add(e5);
        list.add(e6);

        list.forEach(Employee::getName);
        list.forEach(Employee::getSalary);







    }
}
