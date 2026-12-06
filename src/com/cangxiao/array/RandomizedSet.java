package com.cangxiao.array;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * @desc 380. O(1) 时间插入、删除和获取随机元素
 * @author cangxiao
 * @since 2026-12-02
 */
public class RandomizedSet {

   private  int[] elements = null;
   private  Map<Integer,Integer> map = new HashMap<>();
   private  int size = 0;
   private  Random random = new Random();

    public RandomizedSet() {
        elements= new int[200000];
    }

    public boolean insert(int val) {
        if (size >= 200000) {
            return false;
        }
        if (map.containsKey(val)) {
            return false;
        }
        map.put(val,size);
        elements[size++] = val;
        return true;
    }

    public boolean remove(int val) {
        Integer index = map.remove(val);
        if (index == null) {
            return false;
        }
        int last = elements[--size];
        // 判断删除的是否是最后一个元素
        if (index != size) {
            map.put(last, index);
        }
        elements[index] = last;
        return true;
    }

    public int getRandom() {
        return elements[random.nextInt(size)];
    }

    public static void main(String[] args) {
        RandomizedSet randomizedSet = new RandomizedSet();
        System.out.println(randomizedSet.insert(0));
        System.out.println(randomizedSet.getRandom());
//        System.out.println(randomizedSet.insert(1));
        System.out.println(randomizedSet.remove(0));
        System.out.println(randomizedSet.insert(0));
//        System.out.println(randomizedSet.remove(1));
//        System.out.println(randomizedSet.getRandom());
    }
}
