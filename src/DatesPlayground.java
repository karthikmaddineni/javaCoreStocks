import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.TimeZone;

public class DatesPlayground {
    public static void main(String[] args) throws ParseException {
        Date date = new Date();
        System.out.println("date value is :"+date);
        //umt or gmt, number seconds since 1 jan 1970
        System.out.println("Epoch Time :"+date.getTime());

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(ZoneId.of("Asia/Singapore")));
        System.out.println("using date-formatter : "+simpleDateFormat.parse("2023-08-02"));

        Instant instant = Instant.now();
        System.out.println("printing instant time     : "+instant);
        System.out.println("Five minutes back in time :"+instant.minusSeconds(300));
        System.out.println("Systems timezone          :"+instant.atZone(ZoneId.systemDefault()));

        LocalDate localDate = LocalDate.now();
        System.out.println("local date now            :"+localDate);
        System.out.println("5months bhindlocaldatenow :"+localDate.minusMonths(5));
        System.out.println("20Weeks bhindlocaldatenow :"+localDate.plusWeeks(20));

        LocalDateTime localDateTime = LocalDateTime.now();
        System.out.println("local datetime now        :"+localDateTime);
        System.out.println("5months bhindlocaldatenow :"+localDateTime.plusHours(5));

        LocalDate localParseDate=  LocalDate.parse("2025-31-09", DateTimeFormatter.ofPattern("yyyy-dd-MM"));
        System.out.println(localParseDate);
    }
}
