package java17.commonClass;

import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;

/**
 * @author hhuabin
 * @description
 * @date 2026-11-27 10:25
 */
public class S21DateJDK1 {

    public static void main(String[] args) {

        S21DateJDK1.testDate();

        S21DateJDK1.testCalendar();

    }

    public static void testDate() {
        // 创建 Date 对象，获取当前日期和时间
        Date date1 = new Date();
        // 年份需要减去 1900
        // Date date1 = new Date(2026 - 1900, 11, 27);

        // 获取时间戳（毫秒）
        long timestamp = date1.getTime();

        // 日期比较
        Date date2 = new Date(timestamp + 86400000L);
        boolean before = date1.before(date2);
        boolean after = date1.after(date2);

        // 日期格式化
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String dateStr = sdf.format(date1);

        System.out.println("当前日期：" + date1);                 // 当前日期：Fri Nov 27 10:38:03 CST 2026
        System.out.println("时间戳：" + timestamp);               // 1795747083627
        System.out.println("格式化日期：" + dateStr);              // 2026-11-27 10:38:03
        System.out.println("date1 是否在 date2 之前：" + before);  // true
        System.out.println("date1 是否在 date2 之后：" + after);   // false
    }

    public static void testCalendar() {
        Calendar calendar = Calendar.getInstance();

        // 获取年月日
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH) + 1;
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        // 获取时分秒
        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        int minute = calendar.get(Calendar.MINUTE);
        int second = calendar.get(Calendar.SECOND);

        System.out.println(year + "-" + month + "-" + day + " " + hour + ":" + minute + ":" + second);  // 2026-11-27 10:28:9

        // 获取时间戳
        long timestamp = calendar.getTimeInMillis(); // 毫秒时间戳
        System.out.println(timestamp);

        // set 方法
        // add() 方法

        // getTime 返回 Date
        Date date = calendar.getTime();
    }
}
