import java.util.ArrayList;
import java.util.List;

public class TypesofFunctionalInterface {
    public static void main(String[] args) {
        List<Integer> list=new ArrayList<>();
        list.add(2);
        list.add(321);
        list.add(123);
        list.add(92);
        list.add(21);

        list.stream().filter(n->n%2==0).map(n->n*n*n).forEach(System.out::println);
    }
}
