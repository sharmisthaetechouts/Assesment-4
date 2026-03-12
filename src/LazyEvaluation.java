import java.util.ArrayList;
import java.util.List;

public class LazyEvaluation {
    public static void main(String[] args) {
        List<Integer> list=new ArrayList<>();
        list.add(2);
        list.add(321);
        list.add(123);
        list.add(92);
        list.add(21);
        list.stream().filter(n->n%2==0 ).map(n->n*n).forEach(System.out::println);
        //Returns a stream consisting of the elements of this stream that match the given predicate.
        //Returns a stream consisting of the results of applying the given function to the elements of this stream.
    }
}
