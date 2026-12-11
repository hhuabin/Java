package java17.S5String;

/**
 * @author hhuabin
 * @description 字符串类使用
 * @date 2026-11-26 11:47
 */
public class S2String {

    public static void main(String[] args) {
        // S2String.testCreate();
        //
        // S2String.isStringEmpty();
        //
        // S2String.isStringEquals();

        S2String.testStringBuilder();
    }

    // 测试定义
    public static void testCreate() {
        // 1. 字符串常量池
        String s1 = "HelloWorld";

        // 2. 编译期常量拼接
        String s2 = "Hello" + "World";

        // 3. new String() 创建
        String s3 = new String("HelloWorld");

        // 4. 运行时拼接
        String s4 = s1 + "";

        // 5. 获取常量池中的引用
        String s5 = s3.intern();

        // 相等的情况
        System.out.println(s1 == s2); // true
        System.out.println(s1 == s5); // true

        // 不相等的情况
        System.out.println(s1 == s3); // false
        System.out.println(s1 == s4); // false
        System.out.println(s3 == s4); // false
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

    public static void testStringBuilder() {
        StringBuilder sb = new StringBuilder("Hello");

        // 追加字符串
        sb.append(" World");
        System.out.println(sb);            // Hello World；（不需要用一个新的变量来接）
        System.out.println(sb.length());   // 11

        // 插入字符
        sb.insert(5, '!');
        System.out.println(sb);            // Hello! World

        // 删除字符
        sb.delete(6, 12);

        // 替换字符
        sb.replace(5, 6, ",");

        // 反转字符串
        sb.reverse();

        String result = sb.toString();    // 将 StringBuilder 转换为 String
        System.out.println(result);       // 输出：,olleH
    }
}
