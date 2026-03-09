package com.chen.method1reference;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

public class Demo4 {
    public static void main(String[] args) {
        //相当于接口的实现类(子类）
//        CarFactory cf =new CarFactory() {
//            @Override
//            public Car getCar(String name) {
//                return new Car(name);
//            }
//        };
        //lambda表达式
//        CarFactory cf =  name-> new Car(name);
        //方法引用
        CarFactory cf =Car::new;


        Car c = cf.getCar("保时捷");
        System.out.println(c.getName());

    }
}
interface CarFactory{
    Car getCar(String  name);
}


@Data
@NoArgsConstructor
@AllArgsConstructor
class Car{
    private String name;
}
