package com.chen.arrayList;

import java.util.ArrayList;

public class Demo1 {
    public static void main(String[] args) {
        //创建ArrayList对象,代表一个集合容器

        ArrayList<String> list = new ArrayList <>();
        list.add("hello");
        list.add("world");
        list.add("java");
        list.add("赵敏");
        System.out.println( list);
        //查看数据
        System.out.println(list.get(0));
        System.out.println(list.get(1));
        //遍历集合
        for (int i = 0; i < list.size(); i++) {
            String s = list.get(i);
            System.out.println(s);
        }
        //删除数据

        list.remove(0);  //删除指定索引的数据
        System.out.println(list.remove("java")); //删除指定元素
        System.out.println(list);
        //修改数据
        list.set(0,"赵敏");
        System.out.println(list);


    }
}
