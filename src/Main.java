import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main {
  public static void main(String[] args) {
    DateTimeFormatter formatter =
        DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy HH:mm:ss");

    System.out.println("Current date and time: "
        + LocalDateTime.now().format(formatter));
  }
}
