import java.util.ArrayList;
import java.util.List;

public class ParallelStreams {
    public static void main(String[] args) {
        List<Integer> list=new ArrayList<>();
        list.add(2);
        list.add(321);
        list.add(123);
        list.add(92);
        list.add(21);

         list.stream().parallel().forEach(System.out::println);
         //Returns an equivalent stream that is unordered.
        // May return itself, either because the stream was already unordered, or because the underlying stream state was modified to be unordered.
    }
}
