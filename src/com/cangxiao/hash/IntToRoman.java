package com.cangxiao.hash;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Author: cangxiao
 * @Since: 25/11/2026
 * @description: 12. 整数转罗马数字
 *
符号	值
I	1
V	5
X	10
L	50
C	100
D	500
M	1000

 */
public class IntToRoman {


    private static final int[] VALUES   = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
    private static final String[] SYMBOLS = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

    public String intToRoman(int num) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < VALUES.length && num > 0; i++) {
            while (num >= VALUES[i]) {
                sb.append(SYMBOLS[i]);
                num -= VALUES[i];
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        new IntToRoman().intToRoman(3749);
    }
}
