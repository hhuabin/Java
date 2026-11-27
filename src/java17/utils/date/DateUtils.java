package java17.utils.date;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * @author hhuabin
 * @description
 * @date 2026-11-27 16:07
 */
public class DateUtils {

    /** 工具类，禁止实例化 */
    private DateUtils() {}

    /** 默认日期格式 */
    public static final String DATE_PATTERN = "yyyy-MM-dd";

    /** 默认日期时间格式 */
    public static final String DATE_TIME_PATTERN = "yyyy-MM-dd HH:mm:ss";

    /** 默认日期格式格式化 */
    public static String formatDate(LocalDate date) {
        return format(date, DATE_PATTERN);
    }

    /** 默认日期时间格式格式化 */
    public static String formatDateTime(LocalDateTime dateTime) {
        return format(dateTime, DATE_TIME_PATTERN);
    }

    /** 自定义格式化 */
    public static String format(LocalDate date, String pattern) {
        if (date == null) {
            return "";
        }
        if  (pattern == null) {
            pattern = DATE_PATTERN;
        }

        return date.format(DateTimeFormatter.ofPattern(pattern));
    }

    /** 自定义格式化 */
    public static String format(LocalDateTime dateTime, String pattern) {
        if (dateTime == null) {
            return "";
        }
        if (pattern == null) {
            pattern = DATE_TIME_PATTERN;
        }

        return dateTime.format(DateTimeFormatter.ofPattern(pattern));
    }

}
