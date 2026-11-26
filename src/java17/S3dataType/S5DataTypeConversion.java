package java17.S3dataType;

/**
 * @author hhuabin
 * @description 数据类型转换
 * @date 2026-11-26 14:28
 */
public class S5DataTypeConversion {

    public static void main(String[] args) {
        S5DataTypeConversion.stringToNumber();
    }

    public static void stringToNumber() {
        String str1 = "10";
        byte num1 = Byte.parseByte(str1);

        String str2 = "100";
        short num2 = Short.parseShort(str2);

        String str3 = "1000";
        int num3 = Integer.parseInt(str3);

        String str4 = "10000";
        long num4 = Long.parseLong(str4);

        String str5 = "12.5";
        float num5 = Float.parseFloat(str5);

        String str6 = "15.68";
        double num6 = Double.parseDouble(str6);

        System.out.println(num1);    // 10
        System.out.println(num2);    // 100
        System.out.println(num3);    // 1000
        System.out.println(num4);    // 10000
        System.out.println(num5);    // 12.5
        System.out.println(num6);    // 15.68
    }
}
