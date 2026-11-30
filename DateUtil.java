import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class DateUtil {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public static String getCurrentDate() {
        return LocalDate.now().format(FORMAT);
    }

    public static String getDueDate() {
        return LocalDate.now().plusDays(15).format(FORMAT);
    }

    // . மற்றும் / குறியீடுகளை - ஆக மாற்றும் Helper Method
    private static String normalizeDate(String dateStr) {
        if (dateStr == null)
            return "";
        return dateStr.trim().replace(".", "-").replace("/", "-");
    }

    // Due Date மற்றும் Return Date-க்கு இடைப்பட்ட நாட்களைக் கணக்கிடுதல்
    public static int getLateDays(String dueDateStr, String returnDateStr) {
        try {
            String cleanDue = normalizeDate(dueDateStr);
            String cleanReturn = normalizeDate(returnDateStr);

            LocalDate dueDate = LocalDate.parse(cleanDue, FORMAT);
            LocalDate returnDate = LocalDate.parse(cleanReturn, FORMAT);

            long days = ChronoUnit.DAYS.between(dueDate, returnDate);
            return days > 0 ? (int) days : 0;
        } catch (Exception e) {
            return -1; // Invalid Date Format
        }
    }

    public static int calculateFine(int lateDays) {
        return lateDays * 10;
    }
}