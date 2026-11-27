package java17.commonClass;

import java17.utils.date.DateUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * @author hhuabin
 * @description
 * @date 2026-11-27 16:15
 */
public class S22DateUtils {
    public static void main(String[] args) {
        System.out.println(DateUtils.formatDate(LocalDate.now()));

        System.out.println(DateUtils.formatDateTime(LocalDateTime.now()));
    }
}
