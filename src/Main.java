import java.time.OffsetDateTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
         String risultatoDataFull =getData1();
         String risultatoDataMedium =getData2();
         String risultatoDataShort =getData3();
        System.out.println(risultatoDataFull);
        System.out.println(risultatoDataShort);
        System.out.println(risultatoDataMedium);


    }

    public static String getData1() {
        ZonedDateTime dateTime = OffsetDateTime.parse("2002-03-01T13:00:00Z").toZonedDateTime();
        System.out.println(dateTime);
        return dateTime.format(DateTimeFormatter.ofLocalizedDateTime(FormatStyle.FULL));


    }
    public static String getData2() {
        ZonedDateTime dateTime = OffsetDateTime.parse("2002-03-01T13:00:00Z").toZonedDateTime();
        return  dateTime.format(DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM));
    }

    public static String getData3() {
        ZonedDateTime dateTime = OffsetDateTime.parse("2002-03-01T13:00:00Z").toZonedDateTime();
        return dateTime.format(DateTimeFormatter.ofLocalizedDateTime(FormatStyle.SHORT));
    }
}