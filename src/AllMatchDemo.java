import java.util.ArrayList;
import java.util.List;

public class AllMatchDemo {
    public static void main(String[] args) {
        List<Integer> list=new ArrayList<>();
        list.add(2);
        list.add(321);
        list.add(123);
        list.add(92);
        list.add(21);

        boolean result=list.stream().allMatch(n->n%2==0);//Returns whether all elements of this stream match the provided predicate
        System.out.println(result);
    }
}
