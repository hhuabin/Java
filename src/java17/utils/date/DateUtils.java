package java17.utils.date;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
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

    /*************************************** 日期 -> 字符串 ***************************************/

    /** 日期转字符串，使用默认格式化 */
    public static String formatDate(LocalDate date) {
        return formatDate(date, DATE_PATTERN);
    }

    /** 日期转字符串，自定义格式 */
    public static String formatDate(LocalDate date, String pattern) {
        if (date == null) {
            return "";
        }
        if  (pattern == null) {
            pattern = DATE_PATTERN;
        }

        return date.format(DateTimeFormatter.ofPattern(pattern));
    }

    /** 日期时间转字符串，使用默认格式化 */
    public static String formatDateTime(LocalDateTime dateTime) {
        return formatDateTime(dateTime, DATE_TIME_PATTERN);
    }

    /** 日期时间转字符串，自定义格式 */
    public static String formatDateTime(LocalDateTime dateTime, String pattern) {
        if (dateTime == null) {
            return "";
        }
        if (pattern == null) {
            pattern = DATE_TIME_PATTERN;
        }

        return dateTime.format(DateTimeFormatter.ofPattern(pattern));
    }

    /*************************************** 字符串 -> 日期 ***************************************/

    /** 字符串转 LocalDate，使用默认日期格式 */
    public static LocalDate parseDate(String text) {
        return parseDate(text, DATE_PATTERN);
    }

    /** 字符串转 LocalDate，自定义格式 */
    public static LocalDate parseDate(String text, String pattern) {
        if (text == null || text.trim().isEmpty()) {
            return null;
        }
        if (pattern == null) {
            pattern = DATE_PATTERN;
        }
        return LocalDate.parse(text.trim(), DateTimeFormatter.ofPattern(pattern));
    }

    /** 字符串转 LocalDateTime，使用默认日期时间格式 */
    public static LocalDateTime parseDateTime(String text) {
        return parseDateTime(text, DATE_TIME_PATTERN);
    }

    /** 字符串转 LocalDateTime，自定义格式 */
    public static LocalDateTime parseDateTime(String text, String pattern) {
        if (text == null || text.trim().isEmpty()) {
            return null;
        }
        if (pattern == null) {
            pattern = DATE_TIME_PATTERN;
        }
        return LocalDateTime.parse(text.trim(), DateTimeFormatter.ofPattern(pattern));
    }

    /*************************************** 日期 -> 时间戳 ***************************************/

    /** LocalDate 转毫秒时间戳，默认时区 */
    public static long localDateToEpochMilli(LocalDate date) {
        if (date == null) {
            return 0L;
        }
        return date.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    /** LocalDate 转毫秒时间戳，指定时区 */
    public static long localDateToEpochMilli(LocalDate date, ZoneId zoneId) {
        if (date == null) {
            return 0L;
        }
        if (zoneId == null) {
            zoneId = ZoneId.systemDefault();
        }
        return date.atStartOfDay(zoneId).toInstant().toEpochMilli();
    }

    /** LocalDateTime 转毫秒时间戳，默认时区 */
    public static long localDateTimeToEpochMilli(LocalDateTime dateTime) {
        if (dateTime == null) {
            return 0L;
        }
        return dateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    /** LocalDateTime 转毫秒时间戳，指定时区 */
    public static long localDateTimeToEpochMilli(LocalDateTime dateTime, ZoneId zoneId) {
        if (dateTime == null) {
            return 0L;
        }
        if (zoneId == null) {
            zoneId = ZoneId.systemDefault();
        }
        return dateTime.atZone(zoneId).toInstant().toEpochMilli();
    }

    /*************************************** 时间戳 -> 日期 ***************************************/

    /** 毫秒时间戳转 LocalDate，默认时区 */
    public static LocalDate epochMilliToLocalDate(long epochMilli) {
        return epochMilliToLocalDate(epochMilli, ZoneId.systemDefault());
    }

    /** 毫秒时间戳转 LocalDate，指定时区 */
    public static LocalDate epochMilliToLocalDate(long epochMilli, ZoneId zoneId) {
        if (zoneId == null) {
            zoneId = ZoneId.systemDefault();
        }
        return Instant.ofEpochMilli(epochMilli).atZone(zoneId).toLocalDate();
    }

    /** 毫秒时间戳转 LocalDateTime，默认时区 */
    public static LocalDateTime epochMilliToLocalDateTime(long epochMilli) {
        return epochMilliToLocalDateTime(epochMilli, ZoneId.systemDefault());
    }

    /** 毫秒时间戳转 LocalDateTime，指定时区 */
    public static LocalDateTime epochMilliToLocalDateTime(long epochMilli, ZoneId zoneId) {
        if (zoneId == null) {
            zoneId = ZoneId.systemDefault();
        }
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(epochMilli), zoneId);
    }

}
