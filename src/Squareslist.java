import java.util.*;
import java.util.stream.Collectors;

public class Squareslist {
    public static void main(String[] args) {
        List<Integer>list=new ArrayList<>();
        list.add(2);
        list.add(32);
        list.add(12);
        list.add(92);
        list.add(2);

        System.out.println(list);

        List<Integer>list1=list.stream().map((n)->n*n).collect(Collectors.toList());//Returns a stream consisting of the results of applying the given function to the elements of this stream.
        System.out.println(list1);
    }
}
