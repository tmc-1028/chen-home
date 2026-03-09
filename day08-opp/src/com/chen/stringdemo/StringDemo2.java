package com.chen.stringdemo;

public class StringDemo2 {
    public static void main(String[] args) {
        String code = getCode(4);
        System.out.println(code);




    }
    //帮我生成一个指定位数的验证码返回，每位可能是大小写字母或数字
    //用string 变量记住所有要用的字符
    public static String getCode(int n){
        String str = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        String code = "";
        for(int i = 0; i < n; i++){
            //生成一个随机数，范围是0-str.length()-1
            int index = (int)(Math.random() * str.length());
            //获取随机字符
            char ch = str.charAt(index);  //charAT: 获取指定索引处的字符
            code += ch;
        }
        return code;
    }
}
