package java17.utils.regex;

import java17.constant.RegexConstants;

import java.util.regex.Pattern;

/**
 * @author hhuabin
 * @description 正则校验工具类
 * @date 2026-11-26 11:36
 */
public final class RegexUtils {

    /** 工具类，禁止实例化 */
    private RegexUtils() {}

    /**
     * 判断指定字符串是否完全匹配给定的正则表达式
     *
     * @param value 待校验的字符串
     * @param regex 正则表达式
     */
    public static boolean matches(String value, String regex) {
        return value != null && Pattern.matches(regex, value);
    }

    /**
     * 校验是否为合法的 18 位身份证号码
     */
    public static boolean isIdNo(String value) {
        return value != null && RegexConstants.IDNO.matcher(value).matches();
    }

    /**
     * 校验是否为合法的大陆手机号
     */
    public static boolean isMobile(String value) {
        return value != null && RegexConstants.PHONE.matcher(value).matches();
    }

    /**
     * 校验是否为合法的邮箱地址
     */
    public static boolean isEmail(String value) {
        return value != null && RegexConstants.EMAIL.matcher(value).matches();
    }

}
