package java17.S5String;

/**
 * @author hhuabin
 * @description 字符串类使用
 * @date 2026-11-26 11:47
 */
public class S2String {

    public static void main(String[] args) {
        S2String.isStringEmpty();

        S2String.isStringEquals();
    }

    // 字符串判空
    public static void isStringEmpty() {
        String str1 = "";
        String str2 = " ";
        String str3 = null;

        System.out.println("111".isEmpty());
        System.out.println(str1.isEmpty());        // true
        System.out.println(str2.isEmpty());        // false
        // System.out.println(str3.isEmpty());        // NullPointerException 空指针错误

        // 安全判空
        if (str3 == null || str3.isEmpty()) {
            System.out.println("字符串为空");
        }
    }

    // 字符串判等
    public static void isStringEquals() {
        String str = "01";

        // 不建议使用 str.equals("03")，str 是对象，有可能为 null，则会报空指针错误
        if ("03".equals(str)) {
            System.out.println("相等");
        } else {
            System.out.println("不相等");
        }
    }

    // 返回空字符串
    public static String getString() {
        String str = null;
        if (str == null) {
            return "";   // 直接用
        }

        return str;
    }
}
