package com.ljj.CharUtils;

import java.util.OptionalInt;
import java.util.stream.IntStream;

public class CharUtils {

    /**
     * 去除三个重复字符
     * @param strChar
     * @param threeRepeatChar
     * @return
     */
    public static String removeThreeRepeatChar(String strChar,String threeRepeatChar){
        if (null == strChar || strChar.length() < 3){
            return strChar;
        }
        strChar =  strChar.replaceFirst(threeRepeatChar, "");
        return strChar;
    }


    /**
     * 找出第一个重复出现的三个字符
     * @param strChar
     * @return
     */
    public static String getThreeRepeatChar(String strChar){
        if (null == strChar || strChar.length() < 3){
            return "";
        }
        OptionalInt optionalInt = IntStream.range(0, strChar.length() - 2).
                filter(i -> strChar.charAt(i) == strChar.charAt(i + 1) && strChar.charAt(i) == strChar.charAt(i + 2)).findFirst();
        if (optionalInt.isPresent()){
            int index = optionalInt.getAsInt();
            return strChar.substring(index,index+3);
        }else {
            return "";
        }
    }

    /**
     * 替换三个重复字符
     * @param strChar
     * @param threeRepeatChar
     * @return
     */
    public static String replaceThreeRepeatChar(String strChar,String threeRepeatChar){
        if (null == strChar || strChar.length() < 3){
            return strChar;
        }
        int index = strChar.indexOf(threeRepeatChar);
        strChar =  strChar.replaceFirst(threeRepeatChar, String.valueOf((char)(threeRepeatChar.charAt(0)-1)));

        return strChar;
    }

    public static void main(String[] args) {
        String strChar = "abeeeec";
        String threeRepeatChar = getThreeRepeatChar(strChar);
        while (!"".equals(threeRepeatChar)){
            strChar = replaceThreeRepeatChar(strChar,threeRepeatChar);
            System.out.println(strChar);
            threeRepeatChar = getThreeRepeatChar(strChar);
        }
        System.out.println(strChar);
    }
}
