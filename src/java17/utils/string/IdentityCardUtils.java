package java17.utils.string;

import java.util.Calendar;

/**
 * @author hhuabin
 * @description 居民身份证号码工具类（还未验证，以后记得验一验）
 * @date 2026-11-26 16:24
 */
public class IdentityCardUtils {

    /** 第一代居民身份证号正则 */
    public static final String FIRST_IDNO_REGEX = "^([1-6][1-9]|50)\\d{4}\\d{2}((0[1-9])|1[0-2])(([0-2][1-9])|10|20|30|31)\\d{3}";

    /** 第二代居民身份证号正则 */
    public static final String SECOND_IDNO_REGEX = "^([1-6][1-9]|50)\\d{4}(19|20)\\d{2}((0[1-9])|1[0-2])(([0-2][1-9])|10|20|30|31)\\d{3}[0-9Xx]$";

    /** 工具类，禁止实例化 */
    private IdentityCardUtils() {}

    /**
     * 辅助函数：验证日期有效性，判断是不是有效的日期
     *
     * @param year  年份
     * @param month 月份
     * @param day   日
     * @return true-有效日期；false-无效日期
     */
    private static boolean isValidDate(String year, String month, String day) {
        final int y;
        final int m;
        final int d;
        try {
            y = Integer.parseInt(year);
            m = Integer.parseInt(month);
            d = Integer.parseInt(day);
        } catch (NumberFormatException e) {
            // 参数必须是有效数字
            return false;
        }

        // 基本范围检查
        if (m < 1 || m > 12) return false;
        if (d < 1 || d > 31) return false;

        // 创建 Calendar 对象验证
        Calendar calendar = Calendar.getInstance();
        calendar.setLenient(false);
        try {
            calendar.set(y, m - 1, d);
            calendar.get(Calendar.YEAR); // 触发校验，非法日期会抛异常
        } catch (IllegalArgumentException e) {
            return false;
        }

        return calendar.get(Calendar.YEAR) == y
                && calendar.get(Calendar.MONTH) + 1 == m
                && calendar.get(Calendar.DAY_OF_MONTH) == d;
    }

    /**
     * 验证生日日期的有效性
     *
     * @param year  年份
     * @param month 月份
     * @param day   日
     * @return true-有效生日；false-无效生日
     */
    private static boolean isValidBirthdayDate(String year, String month, String day) {
        // 先验证日期是否合法
        if (!isValidDate(year, month, day)) return false;

        int y = Integer.parseInt(year);
        int m = Integer.parseInt(month);
        int d = Integer.parseInt(day);

        // 生日年份不能早于 1900 年
        if (y < 1900) return false;

        // 生日不能是未来日期
        Calendar birthDate = Calendar.getInstance();
        birthDate.setLenient(false);
        birthDate.set(y, m - 1, d, 0, 0, 0);
        birthDate.set(Calendar.MILLISECOND, 0);

        Calendar today = Calendar.getInstance();
        today.set(Calendar.HOUR_OF_DAY, 0);
        today.set(Calendar.MINUTE, 0);
        today.set(Calendar.SECOND, 0);
        today.set(Calendar.MILLISECOND, 0);

        return !birthDate.after(today);
    }

    /**
     * 居民身份证号码格式校验，默认使用第二代身份证校验
     *
     * @param idCardNumber 身份证号码
     * @param enableFirst  是否开启第一代身份证校验
     * @return true-通过校验；false-校验失败
     */
    public static boolean validateIdentityCard(String idCardNumber, boolean enableFirst) {
        if (idCardNumber == null) return false;

        if (enableFirst && idCardNumber.length() == 15) {
            // 15位身份证开启第一代身份证检验
            return validateFirstIdCard(idCardNumber);
        }
        return validateSecondIdCard(idCardNumber);
    }

    /**
     * 居民身份证号码格式校验，默认使用第二代身份证校验
     *
     * @param idCardNumber 身份证号码
     * @return true 通过校验；false 校验失败
     */
    public static boolean validateIdentityCard(String idCardNumber) {
        return validateIdentityCard(idCardNumber, false);
    }

    /**
     * 第一代居民身份证号码格式校验
     * 规则：1999年之前发放：6位地区码 + 6位出生日期（YYMMDD） + 3位顺序码（无校验码，15位是性别），共15位
     *
     * @param idCardNumber 15位身份证号码
     * @return true 通过校验；false 校验失败
     */
    public static boolean validateFirstIdCard(String idCardNumber) {
        if (idCardNumber == null) return false;

        if (!idCardNumber.matches(FIRST_IDNO_REGEX)) return false;

        // 补全年份为19xx
        int year = Integer.parseInt("19" + idCardNumber.substring(6, 8));
        int month = Integer.parseInt(idCardNumber.substring(8, 10));
        int day = Integer.parseInt(idCardNumber.substring(10, 12));

        Calendar date = Calendar.getInstance();
        date.setLenient(false);
        try {
            date.set(year, month - 1, day);
            date.get(Calendar.YEAR);
        } catch (IllegalArgumentException e) {
            return false;
        }

        return date.get(Calendar.YEAR) == year
                && date.get(Calendar.MONTH) + 1 == month
                && date.get(Calendar.DAY_OF_MONTH) == day;
    }

    /**
     * 第二代居民身份证号码格式校验
     * 规则：6位地区码 + 8位出生日期（YYYYMMDD） + 3位顺序码（17位是性别） + 1位校验码，共18位
     *
     * @param idCardNumber 18位身份证号码
     * @return true-通过校验；false-校验失败
     */
    public static boolean validateSecondIdCard(String idCardNumber) {
        if (idCardNumber == null) return false;

        // 计算支持年份，从 二十世纪 至 本世纪
        StringBuilder supportYear = new StringBuilder("19");
        int maxSupportYear = Calendar.getInstance().get(Calendar.YEAR) / 100;
        for (int year = 20; year <= maxSupportYear; year++) {
            supportYear.append('|').append(year);
        }
        String pattern = "^([1-6][1-9]|50)\\d{4}(" + supportYear + ")\\d{2}((0[1-9])|1[0-2])(([0-2][1-9])|10|20|30|31)\\d{3}[0-9Xx]$";
        if (!idCardNumber.matches(pattern)) return false;

        // 验证日期
        int year = Integer.parseInt(idCardNumber.substring(6, 10));
        int month = Integer.parseInt(idCardNumber.substring(10, 12));
        int day = Integer.parseInt(idCardNumber.substring(12, 14));

        Calendar date = Calendar.getInstance();
        date.setLenient(false);
        try {
            date.set(year, month - 1, day);
            date.get(Calendar.YEAR);
        } catch (IllegalArgumentException e) {
            return false;
        }
        if (date.get(Calendar.YEAR) != year
                || date.get(Calendar.MONTH) + 1 != month
                || date.get(Calendar.DAY_OF_MONTH) != day) {
            return false;
        }

        // 校验位权重
        int[] weights = {7, 9, 10, 5, 8, 4, 2, 1, 6, 3, 7, 9, 10, 5, 8, 4, 2};
        // 校验码对应值
        char[] checkCodes = {'1', '0', 'X', '9', '8', '7', '6', '5', '4', '3', '2'};

        // 计算校验码
        int sum = 0;
        for (int i = 0; i < weights.length; i++) {
            sum += weights[i] * (idCardNumber.charAt(i) - '0');
        }
        char checkCode = checkCodes[sum % 11];

        // 验证校验码
        return checkCode == Character.toUpperCase(idCardNumber.charAt(17));
    }

    /**
     * 根据身份证号获取性别
     *
     * @param idCardNumber 身份证号码
     * @param enableFirst  是否开启第一代身份证校验
     * @return -1-未知 | 0-女 | 1-男
     */
    public static int getGenderFromId(String idCardNumber, boolean enableFirst) {
        int genderDigit = -1;
        if (enableFirst && idCardNumber != null && idCardNumber.length() == 15 && validateFirstIdCard(idCardNumber)) {
            // 第一代身份证
            genderDigit = idCardNumber.charAt(14) - '0';
        } else if (idCardNumber != null && idCardNumber.length() == 18 && validateSecondIdCard(idCardNumber)) {
            // 第二代身份证
            genderDigit = idCardNumber.charAt(16) - '0';
        } else {
            return -1;
        }
        if (genderDigit < 0 || genderDigit > 9) return -1;
        // 获取性别
        return genderDigit % 2;
    }

    /**
     * 根据身份证号获取性别
     *
     * @param idCardNumber 身份证号码
     * @return -1-未知 | 0-女 | 1-男
     */
    public static int getGenderFromId(String idCardNumber) {
        return getGenderFromId(idCardNumber, false);
    }

    /**
     * 根据身份证号获取生日（YYYYMMDD格式）
     *
     * @param idCardNumber 身份证号码
     * @param enableFirst  是否开启第一代身份证校验
     * @return 生日字符串，无效时返回空字符串
     */
    public static String getBirthdayFromId(String idCardNumber, boolean enableFirst) {
        String birthday = "";
        if (enableFirst && idCardNumber != null && idCardNumber.length() == 15 && validateFirstIdCard(idCardNumber)) {
            // 第一代身份证
            birthday = "19" + idCardNumber.substring(6, 12);   // YY → 19YY
        } else if (idCardNumber != null && idCardNumber.length() == 18 && validateSecondIdCard(idCardNumber)) {
            // 第二代身份证
            birthday = idCardNumber.substring(6, 14);
        }
        // 由于 validateFirstIdCard、validateSecondIdCard 做了 isValidDate 校验，所以这里不用再做 isValidDate 校验
        return birthday;
    }

    /**
     * 根据身份证号获取生日（YYYYMMDD格式）
     *
     * @param idCardNumber 身份证号码
     * @return 生日字符串，无效时返回空字符串
     */
    public static String getBirthdayFromId(String idCardNumber) {
        return getBirthdayFromId(idCardNumber, false);
    }
}
