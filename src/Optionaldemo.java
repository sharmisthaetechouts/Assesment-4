import java.util.Optional;

class State{
    String statename;
}
class City{
    State city;
}

public class Optionaldemo {
    public static void main(String[] args) {
        City p1= new City();
       // System.out.println(p1.city.statename);

        String city=Optional.ofNullable(p1.city).map(a->a.statename).orElse("Not found");
        System.out.println(city);
    }
}
