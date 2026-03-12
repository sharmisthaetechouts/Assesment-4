import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Averageoflist {
    public static void main(String[] args) {
        List<Double> list=new ArrayList<>();
        list.add(2.9);
        list.add(32.8);
        list.add(12.0);
        list.add(92.9);
        list.add(2.8);
        double avg=list.stream().collect(Collectors.averagingDouble(n->n));//Returns a Collector that produces the
        // arithmetic mean of a double-valued function applied to the input elements. If no elements are present, the result is 0.
        System.out.println("The average is : "+ avg );
    }
}
