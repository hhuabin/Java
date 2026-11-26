package java17.S5String;

import java17.utils.regex.RegexUtils;

/**
 * @author hhuabin
 * @description 正则表达式
 * @date 2026-11-26 11:48
 */
public class S3Pattern {

    public static void main(String[] args) {
        System.out.println(RegexUtils.isMobile("13812345678"));

        S3Pattern.stringPattern();
    }

    public static void stringPattern() {
        String phone = "13812345678";

        // 校验手机号格式
        boolean valid = phone.matches("^1[3-9]\\d{9}$");

        System.out.println(valid); // true
    }
}
