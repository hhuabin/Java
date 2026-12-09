package java17.S8classAndExtends;

import java17.enums.City;
import java17.enums.ResultCode;

/**
 * @author hhuabin
 * @description
 * @date 2026-12-09 11:07
 */
public class S4enum {

    public static void main(String[] args) {
        // S4enum.testValues();
        // S4enum.testValueof();
        // S4enum.testOrdinal();
        // S4enum.testCompareTo();

        S4enum.testResultCode();
    }

    public static void testValues() {
        for (City city : City.values()) {
            System.out.println(city);          // Enum.toString() 默认返回 name()
        }
    }

    public static void testValueof() {
        City city = City.valueOf("BEIJING");

        System.out.println(city); // BEIJING
    }

    public static void testOrdinal() {
        City city = City.SHANGHAI;

        System.out.println(city.name());       // SHANGHAI
        System.out.println(city.ordinal());    // 1
    }

    public static void testCompareTo() {
        System.out.println(City.BEIJING.compareTo(City.SHANGHAI));   // -1
        System.out.println(City.SHANGHAI.compareTo(City.BEIJING));   // 1
        System.out.println(City.BEIJING.compareTo(City.BEIJING));    // 0
    }

    public static void testResultCode() {
        ResultCode success = ResultCode.SUCCESS;

        System.out.println(success.ordinal());       // 0

        for (ResultCode resultCode : ResultCode.values()) {
            System.out.println(resultCode);
        }
    }
}
