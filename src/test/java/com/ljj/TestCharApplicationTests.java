package com.ljj;

import com.ljj.CharUtils.CharUtils;
import com.ljj.handlerChar.IHandlerChar;
import com.ljj.handlerChar.impl.RemoveThreeRepeatCharImpl;
import com.ljj.handlerChar.impl.ReplaceThreeRepeatCharImpl;
import org.apache.el.stream.Stream;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;

class TestCharApplicationTests {

    private IHandlerChar handlerChar;

    /**
     * 去除三个重复字符
     */
    @Test
    void removeThreeRepeatChar() {
        String[] strChars = {"ab","bbb","abbcccbddd","abbbdddeee","aabcccbbad"};
        handlerChar = new RemoveThreeRepeatCharImpl();
        Arrays.stream(strChars).forEach(strChar -> {System.out.println("------" + strChar+ "-------");handlerChar.handlerChar(strChar);});
    }


    /**
     * 把三个重复字符替换成前一个字符
     */
    @Test
    void replaceThreeRepeatCharImpl() {
        String[] strChars = {"ab","bbb","abbccddd","abbbdddeee","abcccbad"};
        handlerChar = new ReplaceThreeRepeatCharImpl();
        Arrays.stream(strChars).forEach(strChar -> {System.out.println("------" + strChar+ "-------");handlerChar.handlerChar(strChar);});
    }

}
