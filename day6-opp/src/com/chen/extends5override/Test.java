package com.chen.extends5override;

public class Test {
    public static void main(String[] args) {
        dog d=new dog();
        d.eat();


    }
}


class dog extends animal{
    @Override
    public void eat(){
        System.out.println("狗吃骨头");
    }

}

class animal {
   public   void eat(){
        System.out.println("动物会吃");
    }

}
