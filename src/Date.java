
import java.io.Serializable;
import java.text.SimpleDateFormat;

public class Date implements Serializable {

    private static final long serialVersionUID = 1L;

    private int day;
    private int month;
    private int year;

    public Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public static Date fromJavaDate(java.util.Date date) {

        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.setTime(date);

        int day = calendar.get(java.util.Calendar.DAY_OF_MONTH);
        int month = calendar.get(java.util.Calendar.MONTH) + 1;
        int year = calendar.get(java.util.Calendar.YEAR);

        return new Date(day, month, year);
    }

    public int getDay() {
        return day;
    }

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    @Override
    public String toString() {
        return String.format("%02d-%02d-%04d", day, month, year);
    }
}
