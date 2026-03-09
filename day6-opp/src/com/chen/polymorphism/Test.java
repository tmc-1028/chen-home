package com.chen.polymorphism;

public class Test {
    public static void main(String[] args) {
        //对象多态,行为多态,变量不多态
        Animal a1 = new Wolf();//小范围赋值给大范围
//        a1.run(); //方法:编译看左边,运行看右边
//       System.out.println(a1.name);//成员变量:编译看左边,运行也看左边 //动物
//
//        Animal a2 = new tortoise();
//        a2.run();
//        Wolf w1= (Wolf) a1;
//        w1.attack();
//        //tortoise t1=(tortoise) a1;
//       if(a1 instanceof tortoise){
//           tortoise t1=(tortoise) a1;
//       }else if(a1 instanceof Wolf){
//           Wolf w11=(Wolf) a1;
//       }
       show(a1);
       Animal a2 = new tortoise();
       show(a2);

    }
    public static void show(Animal a){   //Aniaml a 可以接收所有的子类对象
        System.out.println("开始----");
        a.run();
        //先判断真实类型,再强转
        if(a instanceof Wolf){
            Wolf w1=(Wolf) a;
            w1.attack();  //狼特有
        }
        else if(a instanceof tortoise){
            tortoise t1=(tortoise) a;
            t1.eat();  //乌龟特有
        }
    }
}
