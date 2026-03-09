package qimo4;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import static java.lang.Math.abs;
public class Test {
    public static void main(String[] args){
        Map<String,Double> a=new HashMap<>();
        Scanner sc=new Scanner(System.in);
        double gz=sc.nextDouble();
        double tz=sc.nextDouble();
        double fz=sc.nextDouble();
        double sdf=sc.nextDouble();
        double ys=sc.nextDouble();
        a.put("工资",gz);
        a.put("投资理财",tz);
        a.put("房租",fz);
        a.put("水电费",sdf);
        a.put("饮食购物",ys);
        double sdfzc=a.get("水电费");
        System.out.println("水电费支出："+abs(sdfzc));
        double zzc=0.00;
        double zsr=0.00;
        for(double amout:a.values()){
            if(amout>0){
                zsr+=amout;
            }
            else{
                zzc+=amout;
            }
        }
        System.out.println("本月总收入："+zsr);
        System.out.println("本月总支出："+zzc);
        System.out.println("本月剩余金额："+(zsr-abs(zzc)));

    }
}
