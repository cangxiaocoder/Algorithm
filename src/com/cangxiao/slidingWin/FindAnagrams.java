package com.cangxiao.slidingWin;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author cangxiao
 * @since 2026-12-02
 * @description
 */
public class FindAnagrams {

    public List<Integer> findAnagrams(String s, String p) {

        List<Integer> result = new ArrayList<>();
        int[] pCount = new int[26];
        int pLength = p.length();
        for (int i = 0; i < p.length(); i++) {
            pCount[p.charAt(i) - 'a']++;
        }
        int[] sCount = new int[26];
        int left = 0;
        for (int right = 0; right < s.length(); right++) {
            sCount[s.charAt(right) - 'a']++;
            if (right - left < pLength - 1){
                continue;
            }
            if (Arrays.equals(sCount, pCount)){
                result.add(left);
            }
            sCount[s.charAt(left) - 'a']--;
            left++;
        }

        return result;
    }

    public List<Integer> findAnagrams2(String s, String p) {
        List<Integer> result = new ArrayList<>();
        int[] pCount = new int[26];
        int pLength = p.length();
        for (int i = 0; i < p.length(); i++) {
            pCount[p.charAt(i) - 'a']++;
        }
        int[] sCount = new int[26];
        int left = 0;
        for (int right = 0; right < s.length(); right++) {
            sCount[s.charAt(right) - 'a']++;
            if (right - left < pLength - 1){
                continue;
            }
            if (Arrays.equals(sCount, pCount)){
                result.add(left);
            }
            sCount[s.charAt(left) - 'a']--;
            left++;
        }

        return result;

    }

    public static void main(String[] args) {
        String s = "cbaebabacd";
        String p = "abc";
        FindAnagrams findAnagrams = new FindAnagrams();
        System.out.println(findAnagrams.findAnagrams(s,p));
    }
}
