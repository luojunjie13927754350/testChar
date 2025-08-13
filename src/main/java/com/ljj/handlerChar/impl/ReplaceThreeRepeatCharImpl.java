package com.ljj.handlerChar.impl;

import com.ljj.CharUtils.CharUtils;
import com.ljj.handlerChar.IHandlerChar;

public class ReplaceThreeRepeatCharImpl implements IHandlerChar {
    @Override
    public String handlerChar(String strChar) {
        String threeRepeatChar = CharUtils.getThreeRepeatChar(strChar);
        while (!"".equals(threeRepeatChar)){
            strChar = CharUtils.replaceThreeRepeatChar(strChar,threeRepeatChar);
            System.out.println(strChar);
            threeRepeatChar = CharUtils.getThreeRepeatChar(strChar);
        }
        return strChar;
    }
}
