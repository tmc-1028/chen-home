package com.chen.extends6constructor;


public class Test {
    public static void main(String[] args) {


        //子类构造器必须先调用父类的构造器,在执行自己的构造器
        Zi zi = new Zi();

    }
}

    class Zi extends Fu {
        public Zi(){
            // super(); 调用父类的无参构造方法
            super(666); //默认存在,写不写都有
            System.out.println("子类无参构造");
        }

    }
    class Fu{
        public Fu(){
            System.out.println("父类无参构造");
        }

        public Fu(int a){
            System.out.println("父类有参构造");
        }
    }


