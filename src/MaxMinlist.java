import java.util.*;

class House{

    double roomrent;

    House(double roomrent){
        this.roomrent=roomrent;
    }
}

public class MaxMinlist {
    public static void main(String[] args) {
        House h1=new House(98605);
        House h2=new House(9585);
        House h3=new House(83720);
        House h4=new House(37298);
        House h5=new House(13442);
        House h6=new House(256);
         House h7=new House(357576);
         List<House>list=new ArrayList<>();


        list.add(h1);
        list.add(h2);
        list.add(h3);
        list.add(h4);
        list.add(h5);
        list.add(h6);
        list.add(h7);

       double max=list.stream().mapToDouble((n)->n.roomrent).max().orElse(0);
       double min=  list.stream().mapToDouble((n)->n.roomrent).min().orElse(0);
        System.out.println("The max rent is "+max);
        System.out.println("The min rent is"+min);








    }
}
