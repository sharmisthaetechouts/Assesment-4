import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


public class LocalDateandTime {
    public static void main(String[] args) {

        LocalDate localDate= LocalDate.now();

        DateTimeFormatter format=DateTimeFormatter.ofPattern("dd-mm-yyyy");
        String formatis=localDate.format(format);
        System.out.println(formatis);
    }
}
