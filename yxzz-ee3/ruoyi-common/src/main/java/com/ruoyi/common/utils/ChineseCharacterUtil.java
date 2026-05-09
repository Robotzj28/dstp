package com.ruoyi.common.utils;

//import lombok.extern.slf4j.Slf4j;
import net.sourceforge.pinyin4j.PinyinHelper;
import net.sourceforge.pinyin4j.format.HanyuPinyinOutputFormat;
import net.sourceforge.pinyin4j.format.HanyuPinyinToneType;
import net.sourceforge.pinyin4j.format.exception.BadHanyuPinyinOutputFormatCombination;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

//@Slf4j
public class ChineseCharacterUtil {

    /**
     * 定义输出格式
     */
    public static  HanyuPinyinOutputFormat hpFormat = new HanyuPinyinOutputFormat();
    /**
     * 匹配所有东亚区的语言
     */
    public static String CHINESE_CHAR_REG_SOUTHEAST_ASIA ="^[\u2E80-\u9FFF]+$";
    /**
     * 匹配简体和繁体
     */
    public static String CHINESE_CHAR_REG_SIMPLIFIED_OR_TRADITIONAL ="^[\u4E00-\u9FFF]+$";
    /**
     * 匹配简体
     */
    public static String CHINESE_CHAR_REG_SIMPLIFIED ="[\u4E00-\u9FA5]+$";

    static{
        // 大写格式输出
//        hpFormat.setCaseType(HanyuPinyinCaseType.UPPERCASE);
        // 不需要语调输出
        hpFormat.setToneType(HanyuPinyinToneType.WITHOUT_TONE);
    }

    /***
     * 将汉字转成拼音(取首字母或全拼)
     * @param singleChar
     * @param full 是否全拼
     * @return
     */
    public static String convertChineseChar2Pinyin(String singleChar, boolean full,String regExp ) {

        StringBuffer sb = new StringBuffer();
        if (singleChar == null || "".equals(singleChar.trim())) {
            return "";
        }
        String pinyin = "";
        for (int i = 0; i < singleChar.length(); i++) {
            char unit = singleChar.charAt(i);
            //是汉字，则转拼音
            if (match(String.valueOf(unit), regExp))
            {
                pinyin = convertSingleChineseChar2Pinyin(unit);
                if (full) {
                    sb.append(pinyin);
                } else {
                    sb.append(pinyin.charAt(0));
                }
            } else {
                sb.append(unit);
            }
        }
        return sb.toString();
    }

    /***
     * 将单个汉字转成拼音
     * @param singleChar
     * @return
     */
    private static String convertSingleChineseChar2Pinyin(char singleChar) {
        String[] res;
        StringBuffer sb = new StringBuffer();
        try {
            res = PinyinHelper.toHanyuPinyinStringArray(singleChar, hpFormat);
            //对于多音字，只用第一个拼音
            sb.append(res[0]);
        } catch (Exception e) {
            //log.error("单个汉字转换成字符失败：",e.getMessage());
            return "";
        }
        return sb.toString();
    }

    /***
     * @param str 源字符串
     * @param regex 正则表达式
     * @return 是否匹配
     */
    public static boolean match(String str, String regex) {
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(str);
        return matcher.find();
    }

    /**
     * 汉字字符串的的首拼拼成字符串
     * @param chineseLan
     * @return
     */
    public static String convertChineseLan2PinYinAbbreviation(String chineseLan,String regExp) {
        String ret = "";
        // 将汉字转换为字符数组
        char[] charChineseLan = chineseLan.toCharArray();
        try {
            for (int i = 0; i < charChineseLan.length; i++) {
                if(String.valueOf(charChineseLan[i]).matches(regExp)) {
                    // 如果字符是中文,则将中文转为汉语拼音（获取全拼则去掉红色的代码即可）
                    ret += PinyinHelper.toHanyuPinyinStringArray(charChineseLan[i], hpFormat)[0].substring(0, 1);
                } else {
                    // 如果字符不是中文,则不转换
                    ret += charChineseLan[i];
                }
            }
        } catch (BadHanyuPinyinOutputFormatCombination e) {
            //log.error("获取汉字的的首拼：",e.getMessage());
        }
        return ret;
    }


    /**
     * 判断字符串中是否包含中文汉字
     *
     * @param content
     * @return true至少包含1个
     */
    public static boolean hasChinese(CharSequence content) {
        if (null == content) {
            return false;
        }
        String regex = "[\u2E80-\u2EFF\u2F00-\u2FDF\u31C0-\u31EF\u3400-\u4DBF\u4E00-\u9FFF\uF900-\uFAFF\uD840\uDC00-\uD869\uDEDF\uD869\uDF00-\uD86D\uDF3F\uD86D\uDF40-\uD86E\uDC1F\uD86E\uDC20-\uD873\uDEAF\uD87E\uDC00-\uD87E\uDE1F]+";
        Pattern pattern = Pattern.compile(regex);
        return pattern.matcher(content).find();
    }

    /**
     * 判断字符串是否为中文汉字
     *
     * @param content
     * @return true都是汉字
     */
    public static boolean isChinese(CharSequence content) {
        if (null == content) {
            return false;
        }
        String regex = "[\u2E80-\u2EFF\u2F00-\u2FDF\u31C0-\u31EF\u3400-\u4DBF\u4E00-\u9FFF\uF900-\uFAFF\uD840\uDC00-\uD869\uDEDF\uD869\uDF00-\uD86D\uDF3F\uD86D\uDF40-\uD86E\uDC1F\uD86E\uDC20-\uD873\uDEAF\uD87E\uDC00-\uD87E\uDE1F]+";
        Pattern pattern = Pattern.compile(regex);
        return pattern.matcher(content).matches();
    }


    /**
     * 清理项目名称，移除特殊字符，确保符合GitLab规范
     *
     * @param name 原始项目名称
     * @return 清理后的项目名称
     */
    public static String sanitizeProjectName(String name) {
        if (StringUtils.isEmpty(name)) {
            return "untitled-project";
        }

        // 先转换为拼音（如果是中文）
        String pinyinName;
        try {
            pinyinName = convertChineseChar2Pinyin(name, true, CHINESE_CHAR_REG_SIMPLIFIED);
        } catch (Exception e) {
            // 如果拼音转换失败，使用原始名称
            pinyinName = name;
        }

        // 移除或替换特殊字符，只保留字母、数字、空格、连字符、下划线
        String sanitized = pinyinName.trim()
                .replaceAll("[^\\w\\s\\-_]", "") // 只保留字母、数字、空格、连字符、下划线
                .replaceAll("\\s+", " ") // 合并多个空格为单个空格
                .trim();

        // 如果清理后为空，使用默认名称
        if (StringUtils.isEmpty(sanitized)) {
            return "untitled-project";
        }

        // 限制长度
        if (sanitized.length() > 100) {
            sanitized = sanitized.substring(0, 100).trim();
        }

        return sanitized;
    }

    /**
     * 清理项目路径，转换为小写，用连字符替换空格和特殊字符
     *
     * @param name 原始项目名称
     * @return 清理后的项目路径
     */
    public static String sanitizeProjectPath(String name) {
        if (StringUtils.isEmpty(name)) {
            return "untitled-project";
        }

        // 先转换为拼音（如果是中文）
        String pinyinPath;
        try {
            pinyinPath = convertChineseChar2Pinyin(name, true, CHINESE_CHAR_REG_SIMPLIFIED);
        } catch (Exception e) {
            // 如果拼音转换失败，使用原始名称
            pinyinPath = name;
        }

        // 转换为小写
        String sanitized = pinyinPath.toLowerCase()
                .replaceAll("[^\\w\\-_]", "-") // 将非字母数字字符替换为连字符
                .replaceAll("-+", "-") // 合并多个连字符为单个连字符
                .replaceAll("^-|-$", ""); // 移除开头和结尾的连字符

        // 如果清理后为空，使用默认路径
        if (StringUtils.isEmpty(sanitized)) {
            return "untitled-project";
        }

        // 限制长度
        if (sanitized.length() > 50) {
            sanitized = sanitized.substring(0, 50).replaceAll("-$", "");
        }

        return sanitized;
    }


    public static void main(String[] args) {
        String a = convertChineseLan2PinYinAbbreviation("辽宁舰在东海遇到福建舰很高兴hahaha", CHINESE_CHAR_REG_SIMPLIFIED);
        String b = convertChineseChar2Pinyin("会议名称" , false, CHINESE_CHAR_REG_SIMPLIFIED);
        String c = convertChineseChar2Pinyin("会议类型" , true, CHINESE_CHAR_REG_SIMPLIFIED);
        String d = convertSingleChineseChar2Pinyin('轰');

        boolean b1 = hasChinese("数产集团财务部公共账号@hblt.com");
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        System.out.println(b1);
    }
}
