import org.junit.jupiter.api.Test;

import java.time.OffsetDateTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
   public void getData() {
    String data1 = Main.getData1();
        ZonedDateTime dateTime = OffsetDateTime.parse("2002-03-01T13:00:00Z").toZonedDateTime();
        assertEquals(dateTime.format(DateTimeFormatter.ofLocalizedDateTime(FormatStyle.FULL)), data1);

    }
    @Test
    public void getData2(){
        String data2 = Main.getData2();
        ZonedDateTime dateTime = OffsetDateTime.parse("2002-03-01T13:00:00Z").toZonedDateTime();
        assertEquals(dateTime.format(DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM)), data2);
    }
    @Test
    public void getData3() {
        String data3 = Main.getData3();
        ZonedDateTime dateTime = OffsetDateTime.parse("2002-03-01T13:00:00Z").toZonedDateTime();
        assertEquals(dateTime.format(DateTimeFormatter.ofLocalizedDateTime(FormatStyle.SHORT)), data3);

    }
}