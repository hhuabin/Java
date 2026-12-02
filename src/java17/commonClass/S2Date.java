package java17.commonClass;

import java.time.*;
import java.time.format.DateTimeFormatter;

/**
 * @author hhuabin
 * @description
 * @date 2026-11-27 9:59
 */
public class S2Date {
    public static void main(String[] args) {
        // S2Date.testLocalDate();

        // S2Date.testLocalTime();

        // S2Date.testLocalDateTime();

        S2Date.testInstant();

        // S2Date.testDateTimeFormatter();
    }

    public static void testLocalDate() {

        // 获取当前日期
        LocalDate date1 = LocalDate.now();

        // 指定年月日
        LocalDate date2 = LocalDate.of(2026, 11, 27);

        // 通过字符串创建日期
        LocalDate date3 = LocalDate.parse("2026-11-27");

        System.out.println(date1);               // 2026-11-27
        System.out.println(date2);               // 2026-11-27
        System.out.println(date3);               // 2026-11-27

        // 获取年、月、日
        int year = date1.getYear();              // 2026
        int month = date1.getMonthValue();       // 11
        int day = date1.getDayOfMonth();         // 27

        // 获取星期
        DayOfWeek week = date1.getDayOfWeek();   // FRIDAY

        // 获取一年中的第几天
        int dayOfYear = date1.getDayOfYear();    // 331

        // 获取当月总天数
        int length = date1.lengthOfMonth();      // 30

        // 是否为闰年
        boolean leapYear = date1.isLeapYear();   // false
    }

    public static void testLocalTime() {

        // 获取当前时间
        LocalTime time1 = LocalTime.now();

        // 指定时分秒
        LocalTime time2 = LocalTime.of(9, 30, 15);

        // 通过字符串创建时间
        LocalTime time3 = LocalTime.parse("09:30:15");

        System.out.println(time1);               // 14:46:07.787485500
        System.out.println(time2);               // 09:30:15
        System.out.println(time3);               // 09:30:15

        // 获取时、分、秒
        int hour = time2.getHour();              // 9
        int minute = time2.getMinute();          // 30
        int second = time2.getSecond();          // 15

        // 获取纳秒
        int nano = time1.getNano();              // 787485500
        System.out.println(nano);

        // 增加时间
        LocalTime time4 = time2.plusHours(2);        // 11:30:15
        LocalTime time5 = time2.plusMinutes(30);   // 10:00:15
        LocalTime time6 = time2.plusSeconds(10);   // 09:30:25

        // 减少时间
        LocalTime time7 = time2.minusHours(1);   // 08:30:15

        // 时间比较
        boolean before = time2.isBefore(time7);  // false
        boolean after = time2.isAfter(time7);    // true
        boolean equal = time2.equals(time3);     // true
    }

    public static void testLocalDateTime() {

        // 获取当前日期时间
        LocalDateTime dateTime1 = LocalDateTime.now();

        // 指定年月日时分秒
        LocalDateTime dateTime2 = LocalDateTime.of(2026, 11, 27, 9, 30, 15);

        // 通过 Date 字符串创建日期时间
        LocalDateTime dateTime3 = LocalDateTime.parse("2026-11-27T09:30:15");

        // 通过格式化字符串创建日期时间
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String str = "2026-11-27 09:30:15";
        LocalDateTime dateTime4 = LocalDateTime.parse(str, formatter);

        System.out.println(dateTime1);           // 2026-11-27T14:41:17.725499900
        System.out.println(dateTime2);           // 2026-11-27T09:30:15
        System.out.println(dateTime3);           // 2026-11-27T09:30:15
        System.out.println(dateTime4);           // 2026-11-27T09:30:15

        // 获取年、月、日
        int year = dateTime2.getYear();          // 2026
        int month = dateTime2.getMonthValue();   // 11
        int day = dateTime2.getDayOfMonth();     // 27

        // 获取时、分、秒
        int hour = dateTime2.getHour();          // 9
        int minute = dateTime2.getMinute();      // 30
        int second = dateTime2.getSecond();      // 15

        // 获取日期部分
        LocalDate date = dateTime2.toLocalDate();// 2026-11-27

        // 获取时间部分
        LocalTime time = dateTime2.toLocalTime();// 09:30:15

        // 增加日期时间
        LocalDateTime dateTime5 = dateTime2.plusDays(1);
        // 2026-11-28T09:30:15

        LocalDateTime dateTime6 = dateTime2.plusHours(2);
        // 2026-11-27T11:30:15

        // 减少日期时间
        LocalDateTime dateTime7 = dateTime2.minusMonths(1);
        // 2026-10-27T09:30:15

        // 修改指定字段
        LocalDateTime dateTime8 = dateTime2.withYear(2025);
        // 2025-11-27T09:30:15

        LocalDateTime dateTime9 = dateTime2.withHour(12);
        // 2026-11-27T12:30:15

        // 日期时间比较
        boolean before = dateTime2.isBefore(dateTime5); // true
        boolean after = dateTime2.isAfter(dateTime5);   // false
        boolean equal = dateTime2.isEqual(dateTime3);   // true
    }

    public static void testInstant() {

        // 获取当前时间点
        Instant instant1 = Instant.now();

        // 指定秒级时间戳(2026-11-27 14:30:00)
        Instant instant2 = Instant.ofEpochSecond(1795761000L);

        // 指定毫秒级时间戳(2026-11-27 14:30:00)
        Instant instant3 = Instant.ofEpochMilli(1795761000000L);

        OffsetDateTime offsetDateTime = instant1.atOffset(ZoneOffset.ofHours(8));

        System.out.println(instant1);            // 2026-11-27T06:44:39.915739100Z 注意，这里显示是0时区时间
        System.out.println(instant2);            // 2026-11-27T06:30:00Z 注意，这里显示是 0 时区时间
        System.out.println(instant3);            // 2026-11-27T06:30:00Z 注意，这里显示是 0 时区时间

        // 获取秒级时间戳
        long seconds = instant3.getEpochSecond(); // 1795761000
        System.out.println(seconds);

        // 获取毫秒级时间戳
        long millis = instant3.toEpochMilli();    // 1795761000000
        System.out.println(millis);

        // 获取纳秒部分
        int nano = instant1.getNano();            // 915739100
        System.out.println(nano);

        // 增加时间
        Instant instant4 = instant3.plusSeconds(60);
        // 2026-11-27T01:31:00Z

        // 减少时间
        Instant instant5 = instant3.minusSeconds(30);
        // 2026-11-27T01:29:30Z

        // 时间点比较
        boolean before = instant3.isBefore(instant4); // true
        boolean after = instant3.isAfter(instant4);   // false
        System.out.println(before + " " + after);
    }

    public static void testDateTimeFormatter() {

        // 创建日期时间对象
        LocalDateTime dateTime = LocalDateTime.of(2026, 11, 27, 9, 30, 15);

        // 定义日期格式
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        // 1. 日期时间转字符串
        String str1 = dateTime.format(formatter);
        System.out.println(str1);                // 2026-11-27 09:30:15

        // 2. 字符串转日期时间
        String str2 = "2026-11-27 09:30:15";
        LocalDateTime dateTime2 = LocalDateTime.parse(str2, formatter);
        System.out.println(dateTime2);           // 2026-11-27T09:30:15

        // 3. 日期格式化
        LocalDate date = LocalDate.of(2026, 11, 27);
        DateTimeFormatter formatter2 = DateTimeFormatter.ofPattern("yyyy年MM月dd日");

        String str3 = date.format(formatter2);
        System.out.println(str3);                // 2026年11月27日

        // 4. 时间格式化
        LocalTime time = LocalTime.of(9, 30, 15);
        DateTimeFormatter formatter3 = DateTimeFormatter.ofPattern("HH:mm:ss");

        String str4 = time.format(formatter3);
        System.out.println(str4);                // 09:30:15
    }
}
